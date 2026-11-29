package com.lumenpearson.lessons.core.data.network.v2

import com.connectrpc.MethodSpec
import com.connectrpc.StreamType
import com.lumenpearson.lessons.contract.v2.CreateLinkCodeRequest
import com.lumenpearson.lessons.contract.v2.CreateLinkCodeResponse
import com.lumenpearson.lessons.contract.v2.GetMeRequest
import com.lumenpearson.lessons.contract.v2.GetMeResponse
import com.lumenpearson.lessons.contract.v2.Me
import com.lumenpearson.lessons.contract.v2.UnlinkMeRequest
import com.lumenpearson.lessons.contract.v2.UnlinkMeResponse
import com.lumenpearson.lessons.core.data.network.v2.dto.RoleWireSerializer
import com.lumenpearson.lessons.core.data.repository.DeviceLink

internal class RpcMeRemote(private val rpc: RpcCalls) : MeRemote {
    override suspend fun refresh(observation: CallObservation): DeviceLink =
        completeLink(getMe(observation), observation)

    override suspend fun unlink(observation: CallObservation): DeviceLink {
        val answer = rpc.unary(Unlink, UnlinkMeRequest.getDefaultInstance(), observation)
        return completeLink(answer.me.takeIf { answer.hasMe() }.toDeviceLink(), observation)
    }

    private suspend fun getMe(observation: CallObservation): DeviceLink {
        val answer = rpc.unary(Get, GetMeRequest.getDefaultInstance(), observation)
        return answer.me.takeIf { answer.hasMe() }.toDeviceLink()
    }

    private suspend fun completeLink(link: DeviceLink, observation: CallObservation): DeviceLink {
        if (link.linked) return link
        val codeRequest = observation.followUp()
        val answer = rpc.unary(CreateCode, CreateLinkCodeRequest.getDefaultInstance(), codeRequest)
        return if (answer.hasLinkCode()) link.withLinkCode(answer.linkCode.code, answer.linkCode.botDeepLink)
        else getMe(codeRequest.followUp()).requireReconciledLink()
    }

    private fun Me?.toDeviceLink(): DeviceLink {
        val value = this ?: throw malformedV2Payload("The response has no device identity")
        return deviceLink(value.deviceName, value.linked, RoleWireSerializer.wireName(value.roleValue), value.canEdit)
    }

    private companion object {
        val Get = MethodSpec("lessons.v2.MeService/GetMe", GetMeRequest::class,
            GetMeResponse::class, StreamType.UNARY)
        val Unlink = MethodSpec("lessons.v2.MeService/UnlinkMe", UnlinkMeRequest::class,
            UnlinkMeResponse::class, StreamType.UNARY)
        val CreateCode = MethodSpec("lessons.v2.MeService/CreateLinkCode", CreateLinkCodeRequest::class,
            CreateLinkCodeResponse::class, StreamType.UNARY)
    }
}

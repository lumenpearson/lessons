package com.lumenpearson.lessons.core.data.network.v2

import com.lumenpearson.lessons.core.data.network.v2.dto.CreateLinkCodeRequestDto
import com.lumenpearson.lessons.core.data.network.v2.dto.MeDto
import com.lumenpearson.lessons.core.data.network.v2.dto.UnlinkMeRequestDto
import com.lumenpearson.lessons.core.data.repository.DeviceLink

internal class RestMeRemote(private val api: V2Api) : MeRemote {
    override suspend fun refresh(observation: CallObservation): DeviceLink =
        completeLink(getMe(observation), observation)

    override suspend fun unlink(observation: CallObservation): DeviceLink {
        val body = RestRefusals.body(RestRefusals.request(observation) { api.unlinkMe(UnlinkMeRequestDto(), it) })
        return completeLink(body.me.toDeviceLink(), observation)
    }

    private suspend fun getMe(observation: CallObservation): DeviceLink =
        RestRefusals.body(RestRefusals.request(observation) { api.getMe(it) }).me.toDeviceLink()

    private suspend fun completeLink(link: DeviceLink, observation: CallObservation): DeviceLink {
        if (link.linked) return link
        val codeRequest = observation.followUp()
        val code = RestRefusals.body(RestRefusals.request(codeRequest) {
            api.createLinkCode(CreateLinkCodeRequestDto(), it)
        }).linkCode
        // The response omits the code when Telegram linked the device between calls.
        return if (code == null) getMe(codeRequest.followUp()).requireReconciledLink()
        else link.withLinkCode(code.code, code.botDeepLink)
    }

    private fun MeDto?.toDeviceLink(): DeviceLink {
        val value = this ?: throw malformedV2Payload("The response has no device identity")
        return deviceLink(value.deviceName, value.linked, value.role, value.canEdit)
    }
}

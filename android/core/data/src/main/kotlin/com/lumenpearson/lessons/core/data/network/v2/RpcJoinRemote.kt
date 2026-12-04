package com.lumenpearson.lessons.core.data.network.v2

import com.connectrpc.MethodSpec
import com.connectrpc.StreamType
import com.lumenpearson.lessons.contract.v2.CreateDeviceRequest
import com.lumenpearson.lessons.contract.v2.CreateDeviceResponse
import com.lumenpearson.lessons.core.data.repository.Session

internal class RpcJoinRemote(private val rpc: RpcCalls) : JoinRemote {
    override suspend fun create(code: String, deviceName: String?): ServerAnswer<Session> {
        val observation = CallObservation()
        val answer = rpc.unary(
            Method,
            CreateDeviceRequest.newBuilder().setCode(code).apply {
                if (deviceName != null) setDeviceName(deviceName)
            }.build(),
            observation,
        ).toSession()
        return observation.bind(answer)
    }

    private companion object {
        val Method = MethodSpec("lessons.v2.DeviceService/CreateDevice", CreateDeviceRequest::class,
            CreateDeviceResponse::class, StreamType.UNARY)
    }
}

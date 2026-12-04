package com.lumenpearson.lessons.core.data.network.v2

import com.lumenpearson.lessons.core.data.network.v2.dto.CreateDeviceRequestDto
import com.lumenpearson.lessons.core.data.repository.Session

internal class RestJoinRemote(private val api: V2Api) : JoinRemote {
    override suspend fun create(code: String, deviceName: String?): ServerAnswer<Session> {
        val observation = CallObservation()
        val response = RestRefusals.request(observation) {
            api.createDevice(CreateDeviceRequestDto(code, deviceName), it)
        }
        return observation.bind(RestRefusals.body(response).toSession(response.code()))
    }
}

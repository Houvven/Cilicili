package com.houvven.cilicili.network.serializer

import com.houvven.cilicili.network.model.VideoInfo

object RcmdReasonSerializer :
    EmptyStringAsNullSerializer<VideoInfo.RcmdReason>(VideoInfo.RcmdReason.serializer())

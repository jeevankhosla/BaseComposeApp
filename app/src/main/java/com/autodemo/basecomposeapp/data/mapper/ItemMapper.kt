package com.autodemo.basecomposeapp.data.mapper

import com.autodemo.basecomposeapp.data.remote.dto.ItemDto
import com.autodemo.basecomposeapp.domain.model.Item

fun ItemDto.toDomain(): Item {
    return Item(
        id = id,
        title = title,
        description = body,
        imageUrl = image
    )
}

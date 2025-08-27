package com.example.myapplication.android.ui.core

import android.os.Bundle
import androidx.navigation.NavType
import com.example.myapplication.android.ui.data.model.Device
import com.example.myapplication.android.ui.data.model.Room
import com.google.gson.Gson

class DeviceAssetParamType : NavType<Device>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): Device? {
        return bundle.getParcelable(key)
    }

    override fun parseValue(value: String): Device {
        return Gson().fromJson(value, Device::class.java)
    }

    override fun put(bundle: Bundle, key: String, value: Device) {
        bundle.putParcelable(key, value)
    }
}

class RoomAssetParamType : NavType<Room>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): Room? {
        return bundle.getParcelable(key)
    }

    override fun parseValue(value: String): Room {
        return Gson().fromJson(value, Room::class.java)
    }

    override fun put(bundle: Bundle, key: String, value: Room) {
        bundle.putParcelable(key, value)
    }
}
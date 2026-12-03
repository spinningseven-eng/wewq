package com.example.wewq

object BitUtils {

    //превращение инт в строку из 32 бит
    fun toBinString(value: Int): String {
        val bin = Integer.toBinaryString(value).padStart(32, '0')
        return bin.chunked(8).joinToString(" ")
    }

    //в хек
    fun toHexString(value: Int): String {
        return "0x" + Integer.toHexString(value).uppercase().padStart(8, '0')
    }
}
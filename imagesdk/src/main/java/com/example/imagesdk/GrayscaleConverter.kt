package com.example.imagesdk

object GrayscaleConverter {
    init {
        System.loadLibrary("native-lib")
    }

    external fun convertToGray(inputMatAddr: Long, outputMatAddr: Long)
}
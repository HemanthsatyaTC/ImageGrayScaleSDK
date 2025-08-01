//
// Created by Hemanth on 7/31/25.
//

#include "grayscale.h"
#include <jni.h>
#include <opencv2/opencv.hpp>

extern "C"
JNIEXPORT void JNICALL
Java_com_example_imagesdk_GrayscaleConverter_convertToGray(
        JNIEnv* env, jobject thiz, jlong matAddrInput, jlong matAddrOutput) {
        cv::Mat& input = *(cv::Mat*)matAddrInput;
        cv::Mat& output = *(cv::Mat*)matAddrOutput;
        cv::cvtColor(input, output, cv::COLOR_BGR2GRAY);
}

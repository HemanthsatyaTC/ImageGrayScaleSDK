cmake_minimum_required(VERSION 3.22.1)
project("imagesdk")

find_package(OpenCV REQUIRED core imgproc)

add_library(native-lib SHARED grayscale.cpp)

target_link_libraries(native-lib ${OpenCV_LIBS} log)

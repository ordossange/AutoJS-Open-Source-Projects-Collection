Place converted ncnn model files here:

  inference.ncnn.param
  inference.ncnn.bin

These are not ONNX files. Convert from PP-OCRv6 inference.onnx with ncnn/pnnx tools. If layer names differ, patch app/src/main/jni/ppocrv6ncnn_core.cpp.

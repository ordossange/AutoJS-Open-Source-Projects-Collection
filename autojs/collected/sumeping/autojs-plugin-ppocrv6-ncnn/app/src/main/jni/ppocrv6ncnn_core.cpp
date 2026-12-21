// PPOCRv6NcnnCore Core Implementation (Simplified for AutoJs Plugin)
// Based on ncnn PPOCRv6NcnnCore by Tencent
// Removed draw functionality and font dependencies

#include "ppocrv6ncnn_core.h"

#include "cpu.h"
#include "net.h"
#include <android/log.h>
#define PLOG(...) __android_log_print(ANDROID_LOG_INFO, "PPOCRv6Ncnn", __VA_ARGS__)

#include <opencv2/core/core.hpp>
#include <opencv2/imgproc/imgproc.hpp>


static double contour_score(const cv::Mat& binary, const std::vector<cv::Point>& contour)
{
    cv::Rect rect = cv::boundingRect(contour);
    if (rect.x < 0)
        rect.x = 0;
    if (rect.y < 0)
        rect.y = 0;
    if (rect.x + rect.width > binary.cols)
        rect.width = binary.cols - rect.x;
    if (rect.y + rect.height > binary.rows)
        rect.height = binary.rows - rect.y;

    cv::Mat binROI = binary(rect);

    cv::Mat mask = cv::Mat::zeros(rect.height, rect.width, CV_8U);
    std::vector<cv::Point> roiContour;
    for (size_t i = 0; i < contour.size(); i++)
    {
        cv::Point pt = cv::Point(contour[i].x - rect.x, contour[i].y - rect.y);
        roiContour.push_back(pt);
    }

    std::vector<std::vector<cv::Point> > roiContours = {roiContour};
    cv::fillPoly(mask, roiContours, cv::Scalar(255));

    double score = cv::mean(binROI, mask).val[0];
    return score / 255.f;
}

static cv::Mat get_rotate_crop_image(const cv::Mat& rgb, const Object& object)
{
    const int orientation = object.orientation;
    const float rw = object.rrect.size.width;
    const float rh = object.rrect.size.height;

    const int target_height = 48;
    const float target_width = rh * target_height / rw;

    cv::Mat dst;

    cv::Point2f corners[4];
    object.rrect.points(corners);

    if (orientation == 0)
    {
        // horizontal text
        std::vector<cv::Point2f> src_pts(3);
        src_pts[0] = corners[0];
        src_pts[1] = corners[1];
        src_pts[2] = corners[3];

        std::vector<cv::Point2f> dst_pts(3);
        dst_pts[0] = cv::Point2f(0, 0);
        dst_pts[1] = cv::Point2f(target_width, 0);
        dst_pts[2] = cv::Point2f(0, target_height);

        cv::Mat tm = cv::getAffineTransform(src_pts, dst_pts);

        cv::warpAffine(rgb, dst, tm, cv::Size(target_width, target_height), cv::INTER_LINEAR, cv::BORDER_REPLICATE);
    }
    else
    {
        // vertical text
        std::vector<cv::Point2f> src_pts(3);
        src_pts[0] = corners[2];
        src_pts[1] = corners[3];
        src_pts[2] = corners[1];

        std::vector<cv::Point2f> dst_pts(3);
        dst_pts[0] = cv::Point2f(0, 0);
        dst_pts[1] = cv::Point2f(target_width, 0);
        dst_pts[2] = cv::Point2f(0, target_height);

        cv::Mat tm = cv::getAffineTransform(src_pts, dst_pts);

        cv::warpAffine(rgb, dst, tm, cv::Size(target_width, target_height), cv::INTER_LINEAR, cv::BORDER_REPLICATE);
    }

    return dst;
}

PPOCRv6NcnnCore::PPOCRv6NcnnCore()
{
    target_size = 640;
}

PPOCRv6NcnnCore::~PPOCRv6NcnnCore()
{
}

int PPOCRv6NcnnCore::load(const char* det_parampath, const char* det_modelpath, const char* rec_parampath, const char* rec_modelpath, bool use_fp16, bool use_gpu)
{
    ppocrv6_det.clear();
    ppocrv6_rec.clear();

    ppocrv6_det.opt.use_fp16_packed = use_fp16;
    ppocrv6_det.opt.use_fp16_storage = use_fp16;
    ppocrv6_det.opt.use_fp16_arithmetic = use_fp16;

#if NCNN_VULKAN
    ppocrv6_det.opt.use_vulkan_compute = use_gpu;
#endif

    if (ppocrv6_det.load_param(det_parampath) != 0)
        return -1;
    if (ppocrv6_det.load_model(det_modelpath) != 0)
        return -2;

    ppocrv6_rec.opt.num_threads = 1;

    ppocrv6_rec.opt.use_fp16_packed = use_fp16;
    ppocrv6_rec.opt.use_fp16_storage = use_fp16;
    ppocrv6_rec.opt.use_fp16_arithmetic = use_fp16;

#if NCNN_VULKAN
    ppocrv6_rec.opt.use_vulkan_compute = use_gpu;
#endif

    if (ppocrv6_rec.load_param(rec_parampath) != 0)
        return -3;
    if (ppocrv6_rec.load_model(rec_modelpath) != 0)
        return -4;

    return 0;
}

int PPOCRv6NcnnCore::load(AAssetManager* mgr, const char* det_parampath, const char* det_modelpath, const char* rec_parampath, const char* rec_modelpath, bool use_fp16, bool use_gpu)
{
    PLOG("load: start, use_fp16=%d use_gpu=%d", use_fp16, use_gpu);
    ppocrv6_det.clear();
    PLOG("load: det cleared");
    ppocrv6_rec.clear();
    PLOG("load: rec cleared");

    ppocrv6_det.opt.num_threads = 1;  // 单线程，避免跨线程调用时 ncnn 线程池冲突
    ppocrv6_det.opt.use_fp16_packed = use_fp16;
    ppocrv6_det.opt.use_fp16_storage = use_fp16;
    ppocrv6_det.opt.use_fp16_arithmetic = use_fp16;

#if NCNN_VULKAN
    ppocrv6_det.opt.use_vulkan_compute = use_gpu;
#endif

    PLOG("load: loading det param");
    if (ppocrv6_det.load_param(mgr, det_parampath) != 0)
        return -1;
    PLOG("load: loading det model");
    if (ppocrv6_det.load_model(mgr, det_modelpath) != 0)
        return -2;
    PLOG("load: det loaded");

    ppocrv6_rec.opt.num_threads = 1;
    ppocrv6_rec.opt.use_fp16_packed = use_fp16;
    ppocrv6_rec.opt.use_fp16_storage = use_fp16;
    ppocrv6_rec.opt.use_fp16_arithmetic = use_fp16;

#if NCNN_VULKAN
    ppocrv6_rec.opt.use_vulkan_compute = use_gpu;
#endif

    PLOG("load: loading rec param");
    if (ppocrv6_rec.load_param(mgr, rec_parampath) != 0)
        return -3;
    PLOG("load: loading rec model");
    if (ppocrv6_rec.load_model(mgr, rec_modelpath) != 0)
        return -4;
    PLOG("load: all done");
    return 0;
}

void PPOCRv6NcnnCore::set_target_size(int _target_size)
{
    target_size = _target_size;
}

int PPOCRv6NcnnCore::detect(const cv::Mat& rgb, std::vector<Object>& objects)
{
    // 强制全局 OpenMP 单线程 —— 跨线程调用时旧线程的 OpenMP 线程池已失效，
    // 任何 #pragma omp parallel 都会崩溃（包括 ncnn 推理内部的卷积/池化）
    ncnn::set_omp_num_threads(1);
    PLOG("detect: start, img=%dx%d", rgb.cols, rgb.rows);

    int img_w = rgb.cols;
    int img_h = rgb.rows;

    const int target_stride = 32;

    int w = img_w;
    int h = img_h;
    float scale = 1.f;
    if (std::max(w, h) > target_size)
    {
        if (w > h)
        {
            scale = (float)target_size / w;
            w = target_size;
            h = h * scale;
        }
        else
        {
            scale = (float)target_size / h;
            h = target_size;
            w = w * scale;
        }
    }

    PLOG("detect: from_pixels_resize start, %dx%d -> %dx%d", img_w, img_h, w, h);
    ncnn::Mat in = ncnn::Mat::from_pixels_resize(rgb.data, ncnn::Mat::PIXEL_RGB2BGR, img_w, img_h, w, h);
    PLOG("detect: from_pixels_resize done");

    int wpad = (w + target_stride - 1) / target_stride * target_stride - w;
    int hpad = (h + target_stride - 1) / target_stride * target_stride - h;
    int top = hpad / 2;
    int bottom = hpad - top;
    int left = wpad / 2;
    int right = wpad - left;
    int new_w = w + wpad;
    int new_h = h + hpad;

    // 手动实现 copy_make_border，绕过 ncnn 内部 OpenMP（跨线程崩溃）
    PLOG("detect: manual padding start, %dx%d -> %dx%d (top=%d bot=%d left=%d right=%d)", w, h, new_w, new_h, top, bottom, left, right);
    ncnn::Mat in_pad(new_w, new_h, in.c, (size_t)4u);
    for (int q = 0; q < in.c; q++) {
        float* outptr = (float*)in_pad.channel(q);
        const float* inptr = (const float*)in.channel(q);
        // 填充常量值
        for (int i = 0; i < new_w * new_h; i++) {
            outptr[i] = 114.f;
        }
        // 拷贝原始数据到中心区域
        for (int y = 0; y < in.h; y++) {
            memcpy(outptr + (y + top) * new_w + left, inptr + y * in.w, in.w * sizeof(float));
        }
    }
    PLOG("detect: manual padding done");

    // 手动实现 substract_mean_normalize，绕过 ncnn 内部 OpenMP
    const float mean_vals[3] = {0.485f * 255.f, 0.456f * 255.f, 0.406f * 255.f};
    const float norm_vals[3] = {1 / 0.229f / 255.f, 1 / 0.224f / 255.f, 1 / 0.225f / 255.f};
    PLOG("detect: manual normalize start");
    for (int q = 0; q < in_pad.c; q++) {
        float* ptr = (float*)in_pad.channel(q);
        float mean = mean_vals[q];
        float norm = norm_vals[q];
        for (int i = 0; i < in_pad.w * in_pad.h; i++) {
            ptr[i] = (ptr[i] - mean) * norm;
        }
    }
    PLOG("detect: manual normalize done");

    PLOG("detect: create_extractor");
    ncnn::Extractor ex = ppocrv6_det.create_extractor();

    ex.input("in0", in_pad);

    PLOG("detect: extracting");
    ncnn::Mat out;
    ex.extract("out0", out);
    PLOG("detect: extract done");

    const float denorm_vals[1] = {255.f};
    out.substract_mean_normalize(0, denorm_vals);

    cv::Mat pred(out.h, out.w, CV_8UC1);
    out.to_pixels(pred.data, ncnn::Mat::PIXEL_GRAY);

    cv::Mat bitmap;
    const float threshold = 0.3f;
    cv::threshold(pred, bitmap, threshold * 255, 255, cv::THRESH_BINARY);

    {
        const float box_thresh = 0.6f;
        const float enlarge_ratio = 1.95f;

        const float min_size = 3 * scale;
        const int max_candidates = 1000;

        std::vector<std::vector<cv::Point> > contours;
        std::vector<cv::Vec4i> hierarchy;

        cv::findContours(bitmap, contours, hierarchy, cv::RETR_LIST, cv::CHAIN_APPROX_SIMPLE);

        contours.resize(std::min(contours.size(), (size_t)max_candidates));

        for (size_t i = 0; i < contours.size(); i++)
        {
            const std::vector<cv::Point>& contour = contours[i];
            if (contour.size() <= 2)
                continue;

            double score = contour_score(pred, contour);
            if (score < box_thresh)
                continue;

            cv::RotatedRect rrect = cv::minAreaRect(contour);

            float rrect_maxwh = std::max(rrect.size.width, rrect.size.height);
            if (rrect_maxwh < min_size)
                continue;

            int orientation = 0;
            if (rrect.angle >= -30 && rrect.angle <= 30 && rrect.size.height > rrect.size.width * 2.7)
            {
                orientation = 1;
            }
            if ((rrect.angle <= -60 || rrect.angle >= 60) && rrect.size.width > rrect.size.height * 2.7)
            {
                orientation = 1;
            }

            if (rrect.angle < -30)
            {
                rrect.angle += 180;
            }
            if (orientation == 0 && rrect.angle < 30)
            {
                rrect.angle += 90;
                std::swap(rrect.size.width, rrect.size.height);
            }
            if (orientation == 1 && rrect.angle >= 60)
            {
                rrect.angle -= 90;
                std::swap(rrect.size.width, rrect.size.height);
            }

            rrect.size.height += rrect.size.width * (enlarge_ratio - 1);
            rrect.size.width *= enlarge_ratio;

            rrect.center.x = (rrect.center.x - (wpad / 2)) / scale;
            rrect.center.y = (rrect.center.y - (hpad / 2)) / scale;
            rrect.size.width = (rrect.size.width) / scale;
            rrect.size.height = (rrect.size.height) / scale;

            Object obj;
            obj.rrect = rrect;
            obj.orientation = orientation;
            obj.prob = score;
            objects.push_back(obj);
        }
    }

    return 0;
}

int PPOCRv6NcnnCore::recognize(const cv::Mat& rgb, Object& object)
{

    cv::Mat roi = get_rotate_crop_image(rgb, object);

    ncnn::Mat in = ncnn::Mat::from_pixels(roi.data, ncnn::Mat::PIXEL_RGB2BGR, roi.cols, roi.rows);

    const float mean_vals[3] = {127.5, 127.5, 127.5};
    const float norm_vals[3] = {1.0 / 127.5, 1.0 / 127.5, 1.0 / 127.5};
    in.substract_mean_normalize(mean_vals, norm_vals);

    ncnn::Extractor ex = ppocrv6_rec.create_extractor();

    ex.input("in0", in);

    ncnn::Mat out;
    ex.extract("out0", out);

    int last_token = 0;

    for (int i = 0; i < out.h; i++)
    {
        const float* p = out.row(i);

        int index = 0;
        float max_score = -9999.f;
        for (int j = 0; j < out.w; j++)
        {
            float score = *p++;
            if (score > max_score)
            {
                max_score = score;
                index = j;
            }
        }

        if (last_token == index)
            continue;

        last_token = index;

        if (index <= 0)
            continue;

        Character ch;
        ch.id = index - 1;
        ch.prob = max_score;

        object.text.push_back(ch);
    }

    return 0;
}

int PPOCRv6NcnnCore::detect_and_recognize(const cv::Mat& rgb, std::vector<Object>& objects)
{
    PLOG("detect_and_recognize: start, rgb=%dx%d", rgb.cols, rgb.rows);
    detect(rgb, objects);
    PLOG("detect_and_recognize: detect done, found %zu objects", objects.size());

    // 不使用 OpenMP 并行 —— 跨线程调用 OpenCV 函数会死锁
    for (size_t i = 0; i < objects.size(); i++)
    {
        PLOG("detect_and_recognize: recognizing object %zu/%zu", i, objects.size());
        recognize(rgb, objects[i]);
    }
    PLOG("detect_and_recognize: all done");

    return 0;
}

int PPOCRv6NcnnCore::draw(cv::Mat& rgb, const std::vector<Object>& objects)
{
    // Draw function not needed for plugin - just return
    return 0;
}

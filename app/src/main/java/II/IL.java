package II;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.mediarouter.media.MediaRouter;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.cast.MediaError;
import com.google.android.material.internal.ViewUtils;
import com.google.logging.type.LogSeverity;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.l;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.sdk.basead.ui.BaseATView;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: renamed from: II.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int[][] f21181IL1Iii = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, TTAdConstant.STYLE_SIZE_RADIO_9_16, 232, 755, 599, 524, 801, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, l.h, 116, 442, 428, l.h, 42, 176, 65}, new int[]{361, 575, 922, 525, 176, 586, 640, MediaError.DetailedErrorCode.DASH_NETWORK, 536, 742, 677, 742, 687, 284, 193, 517, 273, 494, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED, 147, 593, LogSeverity.EMERGENCY_VALUE, 571, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 803, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 231, 390, 685, 330, 63, TTAdConstant.IMAGE_LIST_SIZE_CODE}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 287, 107, 505, 733, 877, 381, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID, 723, 476, 462, 172, 430, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 858, 822, 543, 376, FrameMetricsAggregator.EVERY_DURATION, 400, 672, 762, 283, 184, 440, 35, 519, 31, 460, 594, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 535, 517, 352, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 158, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, 381, 843, 623, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, TTAdConstant.VIDEO_COVER_URL_CODE, 822, 93, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 208, 928, 244, 583, 620, 246, 148, 447, 631, 292, 908, 490, 704, 516, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO, 860, 569, 193, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 129, 186, 236, 287, 192, 775, a.W0, 173, 40, 379, 712, 463, 646, 776, 171, 491, a.Z0, 763, 156, 732, 95, SubsamplingScaleImageView.ORIENTATION_270, 447, 90, 507, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 380, TypedValues.MotionType.TYPE_QUANTIZE_MOTION_PHASE, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, 242, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, BaseATView.g.J, 330, 539, a.Z0, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 905, 786, 138, 720, 858, 194, 311, 913, 275, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 375, 850, 438, 733, 194, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 540, 913, 801, 700, 799, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 257, 284, 549, 209, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, 291, 803, 712, 19, 358, 399, 908, 103, FrameMetricsAggregator.EVERY_DURATION, 51, 8, 517, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, 906, 90, 2, 290, 743, 199, 655, 903, 329, 49, com.smartdigimkt.d2.a.s, 580, 355, 588, 188, 462, 10, 134, 628, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 479, 130, 739, 71, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED, 318, 374, 601, 192, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 142, 673, 687, 234, 722, RendererCapabilities.DECODER_SUPPORT_MASK, 177, 752, TypedValues.MotionType.TYPE_PATHMOTION_ARC, 640, 455, 193, 689, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 805, 641, 48, 60, 732, 621, 895, 544, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, 238, 836, 394, 280, 566, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 9, 647, 550, 73, 914, 342, 126, 32, 681, MediaError.DetailedErrorCode.SMOOTH_NETWORK, 792, 620, 60, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 441, SubsamplingScaleImageView.ORIENTATION_180, 791, 893, 754, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 383, 228, 749, 760, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 54, a.Z0, 134, 54, 834, 299, 922, 191, 910, 532, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 829, 189, 20, 167, 29, 872, 449, 83, 402, 41, 656, 505, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, TTAdConstant.IMAGE_LIST_CODE, 574, 118, 498, 285, 380, 350, 492, 197, 265, 920, 155, 914, 299, 229, 643, 294, 871, 306, 88, 87, 193, 352, 781, 846, 75, 327, 520, 435, 543, 203, TTAdConstant.STYLE_SIZE_RADIO_2_3, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, TTAdConstant.DOWNLOAD_URL_CODE, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, 272, 383, LogSeverity.EMERGENCY_VALUE, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, TTAdConstant.DOWNLOAD_APP_INFO_CODE, 855, 85, 99, 62, 482, SubsamplingScaleImageView.ORIENTATION_180, 20, a.Z0, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, 513, 192, 516, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED, 240, 518, 794, 395, ViewUtils.EDGE_TO_EDGE_FLAGS, 848, 51, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, RendererCapabilities.DECODER_SUPPORT_MASK, 168, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 826, 328, 596, 786, 303, 570, 381, TTAdConstant.VIDEO_COVER_URL_CODE, 641, 156, 237, 151, 429, 531, 207, 676, 710, 89, 168, 304, 402, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, 164, 477, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, 92, 358, 785, a.a1, 357, 850, 836, 827, 736, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, 902, 452, 167, 342, 244, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, a.b1, MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, 711, 472, 420, 245, a.a1, 594, 394, FrameMetricsAggregator.EVERY_DURATION, 327, 589, 777, 699, 688, 43, TTAdConstant.DOWNLOAD_URL_CODE, 842, 383, 721, 521, 560, 644, 714, 559, 62, 145, 873, 663, 713, 159, 672, 729, 624, 59, 193, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 158, 209, 563, 564, 343, 693, 109, TypedValues.MotionType.TYPE_DRAW_PATH, 563, 365, 181, 772, 677, 310, 248, 353, 708, TTAdConstant.IMAGE_LIST_SIZE_CODE, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, TypedValues.CycleType.TYPE_WAVE_OFFSET, 833, 77, 597, 346, 269, 757, 632, 695, 751, MediaError.DetailedErrorCode.SMOOTH_NETWORK, 247, 184, 45, 787, 680, 18, 66, TTAdConstant.DOWNLOAD_APP_INFO_CODE, 369, 54, 492, 228, 613, 830, 922, 437, 519, 644, 905, 789, 420, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, 513, 56, 252, FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, TypedValues.CycleType.TYPE_WAVE_PHASE, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 548, 249, MediaError.DetailedErrorCode.DASH_NETWORK, 881, 699, 535, 673, 782, 210, 815, 905, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, 155, 422, 907, 817, 187, 62, 16, TypedValues.CycleType.TYPE_WAVE_PHASE, 535, 336, 286, 437, 375, 273, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 296, 183, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, TypedValues.CycleType.TYPE_WAVE_OFFSET, 242, 749, MediaError.DetailedErrorCode.DASH_NETWORK, 54, 669, 316, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 46, 656, 447, 171, 616, 464, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 531, a.Z0, MediaError.DetailedErrorCode.DASH_NETWORK, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, TTAdConstant.DOWNLOAD_APP_INFO_CODE, 164, MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA, 899, 165, 726, 600, 325, 498, 655, 357, 752, ViewUtils.EDGE_TO_EDGE_FLAGS, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, TTAdConstant.IMAGE_LIST_SIZE_CODE, 389, 244, 31, 121, 303, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED}};

    public static int ILil(int i) {
        if (i < 0 || i > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i + 1);
    }

    public static String IL1Iii(CharSequence charSequence, int i) {
        int iILil = ILil(i);
        char[] cArr = new char[iILil];
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iILil - 1;
            int iCharAt = (charSequence.charAt(i2) + cArr[i3]) % 929;
            while (i3 > 0) {
                cArr[i3] = (char) ((cArr[i3 - 1] + (929 - ((f21181IL1Iii[i][i3] * iCharAt) % 929))) % 929);
                i3--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * f21181IL1Iii[i][0]) % 929)) % 929);
        }
        StringBuilder sb = new StringBuilder(iILil);
        for (int i4 = iILil - 1; i4 >= 0; i4--) {
            char c = cArr[i4];
            if (c != 0) {
                cArr[i4] = (char) (929 - c);
            }
            sb.append(cArr[i4]);
        }
        return sb.toString();
    }
}

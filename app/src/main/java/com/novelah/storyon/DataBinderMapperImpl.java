package com.novelah.storyon;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.databinding.ActivityAuthorLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityBookDetailBindingImpl;
import com.novelah.storyon.databinding.ActivityBookTypeLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityCardRecordBindingImpl;
import com.novelah.storyon.databinding.ActivityChapterBindingImpl;
import com.novelah.storyon.databinding.ActivityCommentBindingImpl;
import com.novelah.storyon.databinding.ActivityDownloadBindingImpl;
import com.novelah.storyon.databinding.ActivityEmptyBindingImpl;
import com.novelah.storyon.databinding.ActivityErrorRewardedLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityGrabPointsLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityGrabPointsRecordLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityH5BindingImpl;
import com.novelah.storyon.databinding.ActivityHomeBindingImpl;
import com.novelah.storyon.databinding.ActivityLandscapeVideoBindingImpl;
import com.novelah.storyon.databinding.ActivityLanguageSelectBindingImpl;
import com.novelah.storyon.databinding.ActivityMessageNoticeLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityNovelCommentListBindingImpl;
import com.novelah.storyon.databinding.ActivityOfferLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityOffertaskLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityReadBindingImpl;
import com.novelah.storyon.databinding.ActivityReadHistoryBindingImpl;
import com.novelah.storyon.databinding.ActivityRedeemVipLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityReserveTomorrowGoldLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivitySearchDataBindingBindingImpl;
import com.novelah.storyon.databinding.ActivitySettingLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityShortVideoLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivitySplashBindingImpl;
import com.novelah.storyon.databinding.ActivityTaskBindingImpl;
import com.novelah.storyon.databinding.ActivityUserInfoLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityVideoInfoLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityVideoLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityVipSubLayoutBindingImpl;
import com.novelah.storyon.databinding.ActivityWordCollectTaskLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabCheckInReviveLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabCheckInSuccessLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabGoWatchLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabInvestInSuccessLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabInvestPointLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabMissChanceLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabReviveSuccessLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogGrabSharedSuccessLayoutBindingImpl;
import com.novelah.storyon.databinding.DialogHomeReadMoreBindingImpl;
import com.novelah.storyon.databinding.DialogHomeReadVideoMoreBindingImpl;
import com.novelah.storyon.databinding.DialogSelectResolutionLayoutBindingImpl;
import com.novelah.storyon.databinding.FacebookLoginActivityLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentAllFollowLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentAuthorFollowBindingImpl;
import com.novelah.storyon.databinding.FragmentBookCityBindingImpl;
import com.novelah.storyon.databinding.FragmentBookRackBindingImpl;
import com.novelah.storyon.databinding.FragmentCardRecordBindingImpl;
import com.novelah.storyon.databinding.FragmentEmailFindLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentEmailLoginLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentEmailRegistLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentEmailRegistOrResetpwdSuccessLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentEmailResetPasswordLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentErrorRewardedVoteLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentFacebookGoogleLoginBindingImpl;
import com.novelah.storyon.databinding.FragmentGrabPointsRecordLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentHomeBookBindingImpl;
import com.novelah.storyon.databinding.FragmentInviteTaskLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentMeBindingImpl;
import com.novelah.storyon.databinding.FragmentOfferTaskLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentParagraphRecommendBindingImpl;
import com.novelah.storyon.databinding.FragmentPlayletCommentLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentRankBindingImpl;
import com.novelah.storyon.databinding.FragmentRecommendNovelBindingImpl;
import com.novelah.storyon.databinding.FragmentShortVideoLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentTabFollowBindingImpl;
import com.novelah.storyon.databinding.FragmentTaskcenterLayoutBindingImpl;
import com.novelah.storyon.databinding.FragmentTypeNovelBindingImpl;
import com.novelah.storyon.databinding.FragmentViewHistoryBindingImpl;
import com.novelah.storyon.databinding.FrgMyCommentLayoutBindingImpl;
import com.novelah.storyon.databinding.FrgWebPageLayoutBindingImpl;
import com.novelah.storyon.databinding.HomeMyColumnLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemCollectCardRecordLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemCollectCardRecordNoOpenBindingImpl;
import com.novelah.storyon.databinding.ItemCollectCardRecordOpenBindingImpl;
import com.novelah.storyon.databinding.ItemFollowTypeLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemHomeBookBindingImpl;
import com.novelah.storyon.databinding.ItemHomeReadShareBindingImpl;
import com.novelah.storyon.databinding.ItemHomeShortVideoBindingImpl;
import com.novelah.storyon.databinding.ItemHomeVideoBindingImpl;
import com.novelah.storyon.databinding.ItemHotBookListLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemHotCommentLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemMyNovelCommentLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemSearchBookByKeywordBindingImpl;
import com.novelah.storyon.databinding.ItemTaskcenterReadBookPointBoxLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemTaskcenterReadBookVideoPointBoxLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemTaskcenterReadBookVideoPointLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemTaskcenterReadEarnPointLayoutBindingImpl;
import com.novelah.storyon.databinding.ItemTaskcenterShiwanTaskEarnPointLayoutBindingImpl;
import com.novelah.storyon.databinding.LanguageChooseLayoutBindingImpl;
import com.novelah.storyon.databinding.LayoutOnlyRecycleBindingImpl;
import com.novelah.storyon.databinding.LayoutViewpager2ItemBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointEmptyDataLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointHisDataLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointTopDataLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointsNextOneLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointsNextSuperLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointsNextThreeLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabPointsNextTwoLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewGrabUserLayoutBindingImpl;
import com.novelah.storyon.databinding.ViewItemAuthorRecommendBindingImpl;
import com.novelah.storyon.databinding.ViewReceiveCardBindingImpl;
import com.novelah.storyon.databinding.ViewSendCardNumBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final SparseIntArray f28218IL1Iii;

    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final SparseArray f28219IL1Iii;

        static {
            SparseArray sparseArray = new SparseArray(6);
            f28219IL1Iii = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "keyword");
            sparseArray.put(2, "m");
            sparseArray.put(3, "noLogin");
            sparseArray.put(4, "size");
            sparseArray.put(5, "speed");
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final HashMap f28220IL1Iii;

        static {
            HashMap map = new HashMap(105);
            f28220IL1Iii = map;
            map.put("layout/activity_author_layout_0", Integer.valueOf(R$layout.activity_author_layout));
            map.put("layout/activity_book_detail_0", Integer.valueOf(R$layout.activity_book_detail));
            map.put("layout/activity_book_type_layout_0", Integer.valueOf(R$layout.activity_book_type_layout));
            map.put("layout/activity_card_record_0", Integer.valueOf(R$layout.activity_card_record));
            map.put("layout/activity_chapter_0", Integer.valueOf(R$layout.activity_chapter));
            map.put("layout/activity_comment_0", Integer.valueOf(R$layout.activity_comment));
            map.put("layout/activity_download_0", Integer.valueOf(R$layout.activity_download));
            map.put("layout/activity_empty_0", Integer.valueOf(R$layout.activity_empty));
            map.put("layout/activity_error_rewarded_layout_0", Integer.valueOf(R$layout.activity_error_rewarded_layout));
            map.put("layout/activity_grab_points_layout_0", Integer.valueOf(R$layout.activity_grab_points_layout));
            map.put("layout/activity_grab_points_record_layout_0", Integer.valueOf(R$layout.activity_grab_points_record_layout));
            map.put("layout/activity_h5_0", Integer.valueOf(R$layout.activity_h5));
            map.put("layout/activity_home_0", Integer.valueOf(R$layout.activity_home));
            map.put("layout/activity_landscape_video_0", Integer.valueOf(R$layout.activity_landscape_video));
            map.put("layout/activity_language_select_0", Integer.valueOf(R$layout.activity_language_select));
            map.put("layout/activity_message_notice_layout_0", Integer.valueOf(R$layout.activity_message_notice_layout));
            map.put("layout/activity_novel_comment_list_0", Integer.valueOf(R$layout.activity_novel_comment_list));
            map.put("layout/activity_offer_layout_0", Integer.valueOf(R$layout.activity_offer_layout));
            map.put("layout/activity_offertask_layout_0", Integer.valueOf(R$layout.activity_offertask_layout));
            map.put("layout/activity_read_0", Integer.valueOf(R$layout.activity_read));
            map.put("layout/activity_read_history_0", Integer.valueOf(R$layout.activity_read_history));
            map.put("layout/activity_redeem_vip_layout_0", Integer.valueOf(R$layout.activity_redeem_vip_layout));
            map.put("layout/activity_reserve_tomorrow_gold_layout_0", Integer.valueOf(R$layout.activity_reserve_tomorrow_gold_layout));
            map.put("layout/activity_search_data_binding_0", Integer.valueOf(R$layout.activity_search_data_binding));
            map.put("layout/activity_setting_layout_0", Integer.valueOf(R$layout.activity_setting_layout));
            map.put("layout/activity_short_video_layout_0", Integer.valueOf(R$layout.activity_short_video_layout));
            map.put("layout/activity_splash_0", Integer.valueOf(R$layout.activity_splash));
            map.put("layout/activity_task_0", Integer.valueOf(R$layout.activity_task));
            map.put("layout/activity_user_info_layout_0", Integer.valueOf(R$layout.activity_user_info_layout));
            map.put("layout/activity_video_info_layout_0", Integer.valueOf(R$layout.activity_video_info_layout));
            map.put("layout/activity_video_layout_0", Integer.valueOf(R$layout.activity_video_layout));
            map.put("layout/activity_vip_sub_layout_0", Integer.valueOf(R$layout.activity_vip_sub_layout));
            map.put("layout/activity_word_collect_task_layout_0", Integer.valueOf(R$layout.activity_word_collect_task_layout));
            map.put("layout/dialog_grab_check_in_revive_layout_0", Integer.valueOf(R$layout.dialog_grab_check_in_revive_layout));
            map.put("layout/dialog_grab_check_in_success_layout_0", Integer.valueOf(R$layout.dialog_grab_check_in_success_layout));
            map.put("layout/dialog_grab_go_watch_layout_0", Integer.valueOf(R$layout.dialog_grab_go_watch_layout));
            map.put("layout/dialog_grab_invest_in_success_layout_0", Integer.valueOf(R$layout.dialog_grab_invest_in_success_layout));
            map.put("layout/dialog_grab_invest_point_layout_0", Integer.valueOf(R$layout.dialog_grab_invest_point_layout));
            map.put("layout/dialog_grab_miss_chance_layout_0", Integer.valueOf(R$layout.dialog_grab_miss_chance_layout));
            map.put("layout/dialog_grab_revive_success_layout_0", Integer.valueOf(R$layout.dialog_grab_revive_success_layout));
            map.put("layout/dialog_grab_shared_success_layout_0", Integer.valueOf(R$layout.dialog_grab_shared_success_layout));
            map.put("layout/dialog_home_read_more_0", Integer.valueOf(R$layout.dialog_home_read_more));
            map.put("layout/dialog_home_read_video_more_0", Integer.valueOf(R$layout.dialog_home_read_video_more));
            map.put("layout/dialog_select_resolution_layout_0", Integer.valueOf(R$layout.dialog_select_resolution_layout));
            map.put("layout/facebook_login_activity_layout_0", Integer.valueOf(R$layout.facebook_login_activity_layout));
            map.put("layout/fragment_all_follow_layout_0", Integer.valueOf(R$layout.fragment_all_follow_layout));
            map.put("layout/fragment_author_follow_0", Integer.valueOf(R$layout.fragment_author_follow));
            map.put("layout/fragment_book_city_0", Integer.valueOf(R$layout.fragment_book_city));
            map.put("layout/fragment_book_rack_0", Integer.valueOf(R$layout.fragment_book_rack));
            map.put("layout/fragment_card_record_0", Integer.valueOf(R$layout.fragment_card_record));
            map.put("layout/fragment_email_find_layout_0", Integer.valueOf(R$layout.fragment_email_find_layout));
            map.put("layout/fragment_email_login_layout_0", Integer.valueOf(R$layout.fragment_email_login_layout));
            map.put("layout/fragment_email_regist_layout_0", Integer.valueOf(R$layout.fragment_email_regist_layout));
            map.put("layout/fragment_email_regist_or_resetpwd_success_layout_0", Integer.valueOf(R$layout.fragment_email_regist_or_resetpwd_success_layout));
            map.put("layout/fragment_email_reset_password_layout_0", Integer.valueOf(R$layout.fragment_email_reset_password_layout));
            map.put("layout/fragment_error_rewarded_vote_layout_0", Integer.valueOf(R$layout.fragment_error_rewarded_vote_layout));
            map.put("layout/fragment_facebook_google_login_0", Integer.valueOf(R$layout.fragment_facebook_google_login));
            map.put("layout/fragment_grab_points_record_layout_0", Integer.valueOf(R$layout.fragment_grab_points_record_layout));
            map.put("layout/fragment_home_book_0", Integer.valueOf(R$layout.fragment_home_book));
            map.put("layout/fragment_invite_task_layout_0", Integer.valueOf(R$layout.fragment_invite_task_layout));
            map.put("layout/fragment_me_0", Integer.valueOf(R$layout.fragment_me));
            map.put("layout/fragment_offer_task_layout_0", Integer.valueOf(R$layout.fragment_offer_task_layout));
            map.put("layout/fragment_paragraph_recommend_0", Integer.valueOf(R$layout.fragment_paragraph_recommend));
            map.put("layout/fragment_playlet_comment_layout_0", Integer.valueOf(R$layout.fragment_playlet_comment_layout));
            map.put("layout/fragment_rank_0", Integer.valueOf(R$layout.fragment_rank));
            map.put("layout/fragment_recommend_novel_0", Integer.valueOf(R$layout.fragment_recommend_novel));
            map.put("layout/fragment_short_video_layout_0", Integer.valueOf(R$layout.fragment_short_video_layout));
            map.put("layout/fragment_tab_follow_0", Integer.valueOf(R$layout.fragment_tab_follow));
            map.put("layout/fragment_taskcenter_layout_0", Integer.valueOf(R$layout.fragment_taskcenter_layout));
            map.put("layout/fragment_type_novel_0", Integer.valueOf(R$layout.fragment_type_novel));
            map.put("layout/fragment_view_history_0", Integer.valueOf(R$layout.fragment_view_history));
            map.put("layout/frg_my_comment_layout_0", Integer.valueOf(R$layout.frg_my_comment_layout));
            map.put("layout/frg_web_page_layout_0", Integer.valueOf(R$layout.frg_web_page_layout));
            map.put("layout/home_my_column_layout_0", Integer.valueOf(R$layout.home_my_column_layout));
            map.put("layout/item_collect_card_record_layout_0", Integer.valueOf(R$layout.item_collect_card_record_layout));
            map.put("layout/item_collect_card_record_no_open_0", Integer.valueOf(R$layout.item_collect_card_record_no_open));
            map.put("layout/item_collect_card_record_open_0", Integer.valueOf(R$layout.item_collect_card_record_open));
            map.put("layout/item_follow_type_layout_0", Integer.valueOf(R$layout.item_follow_type_layout));
            map.put("layout/item_home_book_0", Integer.valueOf(R$layout.item_home_book));
            map.put("layout/item_home_read_share_0", Integer.valueOf(R$layout.item_home_read_share));
            map.put("layout/item_home_short_video_0", Integer.valueOf(R$layout.item_home_short_video));
            map.put("layout/item_home_video_0", Integer.valueOf(R$layout.item_home_video));
            map.put("layout/item_hot_book_list_layout_0", Integer.valueOf(R$layout.item_hot_book_list_layout));
            map.put("layout/item_hot_comment_layout_0", Integer.valueOf(R$layout.item_hot_comment_layout));
            map.put("layout/item_my_novel_comment_layout_0", Integer.valueOf(R$layout.item_my_novel_comment_layout));
            map.put("layout/item_search_book_by_keyword_0", Integer.valueOf(R$layout.item_search_book_by_keyword));
            map.put("layout/item_taskcenter_read_book_point_box_layout_0", Integer.valueOf(R$layout.item_taskcenter_read_book_point_box_layout));
            map.put("layout/item_taskcenter_read_book_video_point_box_layout_0", Integer.valueOf(R$layout.item_taskcenter_read_book_video_point_box_layout));
            map.put("layout/item_taskcenter_read_book_video_point_layout_0", Integer.valueOf(R$layout.item_taskcenter_read_book_video_point_layout));
            map.put("layout/item_taskcenter_read_earn_point_layout_0", Integer.valueOf(R$layout.item_taskcenter_read_earn_point_layout));
            map.put("layout/item_taskcenter_shiwan_task_earn_point_layout_0", Integer.valueOf(R$layout.item_taskcenter_shiwan_task_earn_point_layout));
            map.put("layout/language_choose_layout_0", Integer.valueOf(R$layout.language_choose_layout));
            map.put("layout/layout_only_recycle_0", Integer.valueOf(R$layout.layout_only_recycle));
            map.put("layout/layout_viewpager2_item_0", Integer.valueOf(R$layout.layout_viewpager2_item));
            map.put("layout/view_grab_point_empty_data_layout_0", Integer.valueOf(R$layout.view_grab_point_empty_data_layout));
            map.put("layout/view_grab_point_his_data_layout_0", Integer.valueOf(R$layout.view_grab_point_his_data_layout));
            map.put("layout/view_grab_point_top_data_layout_0", Integer.valueOf(R$layout.view_grab_point_top_data_layout));
            map.put("layout/view_grab_points_next_one_layout_0", Integer.valueOf(R$layout.view_grab_points_next_one_layout));
            map.put("layout/view_grab_points_next_super_layout_0", Integer.valueOf(R$layout.view_grab_points_next_super_layout));
            map.put("layout/view_grab_points_next_three_layout_0", Integer.valueOf(R$layout.view_grab_points_next_three_layout));
            map.put("layout/view_grab_points_next_two_layout_0", Integer.valueOf(R$layout.view_grab_points_next_two_layout));
            map.put("layout/view_grab_user_layout_0", Integer.valueOf(R$layout.view_grab_user_layout));
            map.put("layout/view_item_author_recommend_0", Integer.valueOf(R$layout.view_item_author_recommend));
            map.put("layout/view_receive_card_0", Integer.valueOf(R$layout.view_receive_card));
            map.put("layout/view_send_card_num_0", Integer.valueOf(R$layout.view_send_card_num));
        }
    }

    public final ViewDataBinding IL1Iii(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 1:
                if ("layout/activity_author_layout_0".equals(obj)) {
                    return new ActivityAuthorLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_author_layout is invalid. Received: " + obj);
            case 2:
                if ("layout/activity_book_detail_0".equals(obj)) {
                    return new ActivityBookDetailBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_book_detail is invalid. Received: " + obj);
            case 3:
                if ("layout/activity_book_type_layout_0".equals(obj)) {
                    return new ActivityBookTypeLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_book_type_layout is invalid. Received: " + obj);
            case 4:
                if ("layout/activity_card_record_0".equals(obj)) {
                    return new ActivityCardRecordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_card_record is invalid. Received: " + obj);
            case 5:
                if ("layout/activity_chapter_0".equals(obj)) {
                    return new ActivityChapterBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_chapter is invalid. Received: " + obj);
            case 6:
                if ("layout/activity_comment_0".equals(obj)) {
                    return new ActivityCommentBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_comment is invalid. Received: " + obj);
            case 7:
                if ("layout/activity_download_0".equals(obj)) {
                    return new ActivityDownloadBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_download is invalid. Received: " + obj);
            case 8:
                if ("layout/activity_empty_0".equals(obj)) {
                    return new ActivityEmptyBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_empty is invalid. Received: " + obj);
            case 9:
                if ("layout/activity_error_rewarded_layout_0".equals(obj)) {
                    return new ActivityErrorRewardedLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_error_rewarded_layout is invalid. Received: " + obj);
            case 10:
                if ("layout/activity_grab_points_layout_0".equals(obj)) {
                    return new ActivityGrabPointsLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_grab_points_layout is invalid. Received: " + obj);
            case 11:
                if ("layout/activity_grab_points_record_layout_0".equals(obj)) {
                    return new ActivityGrabPointsRecordLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_grab_points_record_layout is invalid. Received: " + obj);
            case 12:
                if ("layout/activity_h5_0".equals(obj)) {
                    return new ActivityH5BindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_h5 is invalid. Received: " + obj);
            case 13:
                if ("layout/activity_home_0".equals(obj)) {
                    return new ActivityHomeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_home is invalid. Received: " + obj);
            case 14:
                if ("layout/activity_landscape_video_0".equals(obj)) {
                    return new ActivityLandscapeVideoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_landscape_video is invalid. Received: " + obj);
            case 15:
                if ("layout/activity_language_select_0".equals(obj)) {
                    return new ActivityLanguageSelectBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_language_select is invalid. Received: " + obj);
            case 16:
                if ("layout/activity_message_notice_layout_0".equals(obj)) {
                    return new ActivityMessageNoticeLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_message_notice_layout is invalid. Received: " + obj);
            case 17:
                if ("layout/activity_novel_comment_list_0".equals(obj)) {
                    return new ActivityNovelCommentListBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_novel_comment_list is invalid. Received: " + obj);
            case 18:
                if ("layout/activity_offer_layout_0".equals(obj)) {
                    return new ActivityOfferLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_offer_layout is invalid. Received: " + obj);
            case 19:
                if ("layout/activity_offertask_layout_0".equals(obj)) {
                    return new ActivityOffertaskLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_offertask_layout is invalid. Received: " + obj);
            case 20:
                if ("layout/activity_read_0".equals(obj)) {
                    return new ActivityReadBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_read is invalid. Received: " + obj);
            case 21:
                if ("layout/activity_read_history_0".equals(obj)) {
                    return new ActivityReadHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_read_history is invalid. Received: " + obj);
            case 22:
                if ("layout/activity_redeem_vip_layout_0".equals(obj)) {
                    return new ActivityRedeemVipLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_redeem_vip_layout is invalid. Received: " + obj);
            case 23:
                if ("layout/activity_reserve_tomorrow_gold_layout_0".equals(obj)) {
                    return new ActivityReserveTomorrowGoldLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_reserve_tomorrow_gold_layout is invalid. Received: " + obj);
            case 24:
                if ("layout/activity_search_data_binding_0".equals(obj)) {
                    return new ActivitySearchDataBindingBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_search_data_binding is invalid. Received: " + obj);
            case 25:
                if ("layout/activity_setting_layout_0".equals(obj)) {
                    return new ActivitySettingLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_setting_layout is invalid. Received: " + obj);
            case 26:
                if ("layout/activity_short_video_layout_0".equals(obj)) {
                    return new ActivityShortVideoLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_short_video_layout is invalid. Received: " + obj);
            case 27:
                if ("layout/activity_splash_0".equals(obj)) {
                    return new ActivitySplashBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_splash is invalid. Received: " + obj);
            case 28:
                if ("layout/activity_task_0".equals(obj)) {
                    return new ActivityTaskBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_task is invalid. Received: " + obj);
            case 29:
                if ("layout/activity_user_info_layout_0".equals(obj)) {
                    return new ActivityUserInfoLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_user_info_layout is invalid. Received: " + obj);
            case 30:
                if ("layout/activity_video_info_layout_0".equals(obj)) {
                    return new ActivityVideoInfoLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_video_info_layout is invalid. Received: " + obj);
            case 31:
                if ("layout/activity_video_layout_0".equals(obj)) {
                    return new ActivityVideoLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_video_layout is invalid. Received: " + obj);
            case 32:
                if ("layout/activity_vip_sub_layout_0".equals(obj)) {
                    return new ActivityVipSubLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_vip_sub_layout is invalid. Received: " + obj);
            case 33:
                if ("layout/activity_word_collect_task_layout_0".equals(obj)) {
                    return new ActivityWordCollectTaskLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_word_collect_task_layout is invalid. Received: " + obj);
            case 34:
                if ("layout/dialog_grab_check_in_revive_layout_0".equals(obj)) {
                    return new DialogGrabCheckInReviveLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_check_in_revive_layout is invalid. Received: " + obj);
            case 35:
                if ("layout/dialog_grab_check_in_success_layout_0".equals(obj)) {
                    return new DialogGrabCheckInSuccessLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_check_in_success_layout is invalid. Received: " + obj);
            case 36:
                if ("layout/dialog_grab_go_watch_layout_0".equals(obj)) {
                    return new DialogGrabGoWatchLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_go_watch_layout is invalid. Received: " + obj);
            case 37:
                if ("layout/dialog_grab_invest_in_success_layout_0".equals(obj)) {
                    return new DialogGrabInvestInSuccessLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_invest_in_success_layout is invalid. Received: " + obj);
            case 38:
                if ("layout/dialog_grab_invest_point_layout_0".equals(obj)) {
                    return new DialogGrabInvestPointLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_invest_point_layout is invalid. Received: " + obj);
            case 39:
                if ("layout/dialog_grab_miss_chance_layout_0".equals(obj)) {
                    return new DialogGrabMissChanceLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_miss_chance_layout is invalid. Received: " + obj);
            case 40:
                if ("layout/dialog_grab_revive_success_layout_0".equals(obj)) {
                    return new DialogGrabReviveSuccessLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_revive_success_layout is invalid. Received: " + obj);
            case 41:
                if ("layout/dialog_grab_shared_success_layout_0".equals(obj)) {
                    return new DialogGrabSharedSuccessLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_grab_shared_success_layout is invalid. Received: " + obj);
            case 42:
                if ("layout/dialog_home_read_more_0".equals(obj)) {
                    return new DialogHomeReadMoreBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_home_read_more is invalid. Received: " + obj);
            case 43:
                if ("layout/dialog_home_read_video_more_0".equals(obj)) {
                    return new DialogHomeReadVideoMoreBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_home_read_video_more is invalid. Received: " + obj);
            case 44:
                if ("layout/dialog_select_resolution_layout_0".equals(obj)) {
                    return new DialogSelectResolutionLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for dialog_select_resolution_layout is invalid. Received: " + obj);
            case 45:
                if ("layout/facebook_login_activity_layout_0".equals(obj)) {
                    return new FacebookLoginActivityLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for facebook_login_activity_layout is invalid. Received: " + obj);
            case 46:
                if ("layout/fragment_all_follow_layout_0".equals(obj)) {
                    return new FragmentAllFollowLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_all_follow_layout is invalid. Received: " + obj);
            case 47:
                if ("layout/fragment_author_follow_0".equals(obj)) {
                    return new FragmentAuthorFollowBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_author_follow is invalid. Received: " + obj);
            case 48:
                if ("layout/fragment_book_city_0".equals(obj)) {
                    return new FragmentBookCityBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_book_city is invalid. Received: " + obj);
            case 49:
                if ("layout/fragment_book_rack_0".equals(obj)) {
                    return new FragmentBookRackBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_book_rack is invalid. Received: " + obj);
            case 50:
                if ("layout/fragment_card_record_0".equals(obj)) {
                    return new FragmentCardRecordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_card_record is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    public final ViewDataBinding ILil(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 51:
                if ("layout/fragment_email_find_layout_0".equals(obj)) {
                    return new FragmentEmailFindLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_email_find_layout is invalid. Received: " + obj);
            case 52:
                if ("layout/fragment_email_login_layout_0".equals(obj)) {
                    return new FragmentEmailLoginLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_email_login_layout is invalid. Received: " + obj);
            case 53:
                if ("layout/fragment_email_regist_layout_0".equals(obj)) {
                    return new FragmentEmailRegistLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_email_regist_layout is invalid. Received: " + obj);
            case 54:
                if ("layout/fragment_email_regist_or_resetpwd_success_layout_0".equals(obj)) {
                    return new FragmentEmailRegistOrResetpwdSuccessLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_email_regist_or_resetpwd_success_layout is invalid. Received: " + obj);
            case 55:
                if ("layout/fragment_email_reset_password_layout_0".equals(obj)) {
                    return new FragmentEmailResetPasswordLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_email_reset_password_layout is invalid. Received: " + obj);
            case 56:
                if ("layout/fragment_error_rewarded_vote_layout_0".equals(obj)) {
                    return new FragmentErrorRewardedVoteLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_error_rewarded_vote_layout is invalid. Received: " + obj);
            case 57:
                if ("layout/fragment_facebook_google_login_0".equals(obj)) {
                    return new FragmentFacebookGoogleLoginBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_facebook_google_login is invalid. Received: " + obj);
            case 58:
                if ("layout/fragment_grab_points_record_layout_0".equals(obj)) {
                    return new FragmentGrabPointsRecordLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_grab_points_record_layout is invalid. Received: " + obj);
            case 59:
                if ("layout/fragment_home_book_0".equals(obj)) {
                    return new FragmentHomeBookBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_home_book is invalid. Received: " + obj);
            case 60:
                if ("layout/fragment_invite_task_layout_0".equals(obj)) {
                    return new FragmentInviteTaskLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_invite_task_layout is invalid. Received: " + obj);
            case 61:
                if ("layout/fragment_me_0".equals(obj)) {
                    return new FragmentMeBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_me is invalid. Received: " + obj);
            case 62:
                if ("layout/fragment_offer_task_layout_0".equals(obj)) {
                    return new FragmentOfferTaskLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_offer_task_layout is invalid. Received: " + obj);
            case 63:
                if ("layout/fragment_paragraph_recommend_0".equals(obj)) {
                    return new FragmentParagraphRecommendBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_paragraph_recommend is invalid. Received: " + obj);
            case 64:
                if ("layout/fragment_playlet_comment_layout_0".equals(obj)) {
                    return new FragmentPlayletCommentLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_playlet_comment_layout is invalid. Received: " + obj);
            case 65:
                if ("layout/fragment_rank_0".equals(obj)) {
                    return new FragmentRankBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_rank is invalid. Received: " + obj);
            case 66:
                if ("layout/fragment_recommend_novel_0".equals(obj)) {
                    return new FragmentRecommendNovelBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_recommend_novel is invalid. Received: " + obj);
            case 67:
                if ("layout/fragment_short_video_layout_0".equals(obj)) {
                    return new FragmentShortVideoLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_short_video_layout is invalid. Received: " + obj);
            case 68:
                if ("layout/fragment_tab_follow_0".equals(obj)) {
                    return new FragmentTabFollowBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_tab_follow is invalid. Received: " + obj);
            case 69:
                if ("layout/fragment_taskcenter_layout_0".equals(obj)) {
                    return new FragmentTaskcenterLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_taskcenter_layout is invalid. Received: " + obj);
            case 70:
                if ("layout/fragment_type_novel_0".equals(obj)) {
                    return new FragmentTypeNovelBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_type_novel is invalid. Received: " + obj);
            case 71:
                if ("layout/fragment_view_history_0".equals(obj)) {
                    return new FragmentViewHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for fragment_view_history is invalid. Received: " + obj);
            case 72:
                if ("layout/frg_my_comment_layout_0".equals(obj)) {
                    return new FrgMyCommentLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for frg_my_comment_layout is invalid. Received: " + obj);
            case 73:
                if ("layout/frg_web_page_layout_0".equals(obj)) {
                    return new FrgWebPageLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for frg_web_page_layout is invalid. Received: " + obj);
            case 74:
                if ("layout/home_my_column_layout_0".equals(obj)) {
                    return new HomeMyColumnLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for home_my_column_layout is invalid. Received: " + obj);
            case 75:
                if ("layout/item_collect_card_record_layout_0".equals(obj)) {
                    return new ItemCollectCardRecordLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_collect_card_record_layout is invalid. Received: " + obj);
            case 76:
                if ("layout/item_collect_card_record_no_open_0".equals(obj)) {
                    return new ItemCollectCardRecordNoOpenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_collect_card_record_no_open is invalid. Received: " + obj);
            case 77:
                if ("layout/item_collect_card_record_open_0".equals(obj)) {
                    return new ItemCollectCardRecordOpenBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_collect_card_record_open is invalid. Received: " + obj);
            case 78:
                if ("layout/item_follow_type_layout_0".equals(obj)) {
                    return new ItemFollowTypeLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_follow_type_layout is invalid. Received: " + obj);
            case 79:
                if ("layout/item_home_book_0".equals(obj)) {
                    return new ItemHomeBookBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_home_book is invalid. Received: " + obj);
            case 80:
                if ("layout/item_home_read_share_0".equals(obj)) {
                    return new ItemHomeReadShareBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_home_read_share is invalid. Received: " + obj);
            case 81:
                if ("layout/item_home_short_video_0".equals(obj)) {
                    return new ItemHomeShortVideoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_home_short_video is invalid. Received: " + obj);
            case 82:
                if ("layout/item_home_video_0".equals(obj)) {
                    return new ItemHomeVideoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_home_video is invalid. Received: " + obj);
            case 83:
                if ("layout/item_hot_book_list_layout_0".equals(obj)) {
                    return new ItemHotBookListLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_hot_book_list_layout is invalid. Received: " + obj);
            case 84:
                if ("layout/item_hot_comment_layout_0".equals(obj)) {
                    return new ItemHotCommentLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_hot_comment_layout is invalid. Received: " + obj);
            case 85:
                if ("layout/item_my_novel_comment_layout_0".equals(obj)) {
                    return new ItemMyNovelCommentLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_my_novel_comment_layout is invalid. Received: " + obj);
            case 86:
                if ("layout/item_search_book_by_keyword_0".equals(obj)) {
                    return new ItemSearchBookByKeywordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_search_book_by_keyword is invalid. Received: " + obj);
            case 87:
                if ("layout/item_taskcenter_read_book_point_box_layout_0".equals(obj)) {
                    return new ItemTaskcenterReadBookPointBoxLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_taskcenter_read_book_point_box_layout is invalid. Received: " + obj);
            case 88:
                if ("layout/item_taskcenter_read_book_video_point_box_layout_0".equals(obj)) {
                    return new ItemTaskcenterReadBookVideoPointBoxLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_taskcenter_read_book_video_point_box_layout is invalid. Received: " + obj);
            case 89:
                if ("layout/item_taskcenter_read_book_video_point_layout_0".equals(obj)) {
                    return new ItemTaskcenterReadBookVideoPointLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_taskcenter_read_book_video_point_layout is invalid. Received: " + obj);
            case 90:
                if ("layout/item_taskcenter_read_earn_point_layout_0".equals(obj)) {
                    return new ItemTaskcenterReadEarnPointLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_taskcenter_read_earn_point_layout is invalid. Received: " + obj);
            case 91:
                if ("layout/item_taskcenter_shiwan_task_earn_point_layout_0".equals(obj)) {
                    return new ItemTaskcenterShiwanTaskEarnPointLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for item_taskcenter_shiwan_task_earn_point_layout is invalid. Received: " + obj);
            case 92:
                if ("layout/language_choose_layout_0".equals(obj)) {
                    return new LanguageChooseLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for language_choose_layout is invalid. Received: " + obj);
            case 93:
                if ("layout/layout_only_recycle_0".equals(obj)) {
                    return new LayoutOnlyRecycleBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_only_recycle is invalid. Received: " + obj);
            case 94:
                if ("layout/layout_viewpager2_item_0".equals(obj)) {
                    return new LayoutViewpager2ItemBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for layout_viewpager2_item is invalid. Received: " + obj);
            case 95:
                if ("layout/view_grab_point_empty_data_layout_0".equals(obj)) {
                    return new ViewGrabPointEmptyDataLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_point_empty_data_layout is invalid. Received: " + obj);
            case 96:
                if ("layout/view_grab_point_his_data_layout_0".equals(obj)) {
                    return new ViewGrabPointHisDataLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_point_his_data_layout is invalid. Received: " + obj);
            case 97:
                if ("layout/view_grab_point_top_data_layout_0".equals(obj)) {
                    return new ViewGrabPointTopDataLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_point_top_data_layout is invalid. Received: " + obj);
            case 98:
                if ("layout/view_grab_points_next_one_layout_0".equals(obj)) {
                    return new ViewGrabPointsNextOneLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_points_next_one_layout is invalid. Received: " + obj);
            case 99:
                if ("layout/view_grab_points_next_super_layout_0".equals(obj)) {
                    return new ViewGrabPointsNextSuperLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_points_next_super_layout is invalid. Received: " + obj);
            case 100:
                if ("layout/view_grab_points_next_three_layout_0".equals(obj)) {
                    return new ViewGrabPointsNextThreeLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_points_next_three_layout is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = f28218IL1Iii.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i3 = (i2 - 1) / 50;
        if (i3 == 0) {
            return IL1Iii(dataBindingComponent, view, i2, tag);
        }
        if (i3 == 1) {
            return ILil(dataBindingComponent, view, i2, tag);
        }
        if (i3 != 2) {
            return null;
        }
        return I1I(dataBindingComponent, view, i2, tag);
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = (Integer) ILil.f28220IL1Iii.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(105);
        f28218IL1Iii = sparseIntArray;
        sparseIntArray.put(R$layout.activity_author_layout, 1);
        sparseIntArray.put(R$layout.activity_book_detail, 2);
        sparseIntArray.put(R$layout.activity_book_type_layout, 3);
        sparseIntArray.put(R$layout.activity_card_record, 4);
        sparseIntArray.put(R$layout.activity_chapter, 5);
        sparseIntArray.put(R$layout.activity_comment, 6);
        sparseIntArray.put(R$layout.activity_download, 7);
        sparseIntArray.put(R$layout.activity_empty, 8);
        sparseIntArray.put(R$layout.activity_error_rewarded_layout, 9);
        sparseIntArray.put(R$layout.activity_grab_points_layout, 10);
        sparseIntArray.put(R$layout.activity_grab_points_record_layout, 11);
        sparseIntArray.put(R$layout.activity_h5, 12);
        sparseIntArray.put(R$layout.activity_home, 13);
        sparseIntArray.put(R$layout.activity_landscape_video, 14);
        sparseIntArray.put(R$layout.activity_language_select, 15);
        sparseIntArray.put(R$layout.activity_message_notice_layout, 16);
        sparseIntArray.put(R$layout.activity_novel_comment_list, 17);
        sparseIntArray.put(R$layout.activity_offer_layout, 18);
        sparseIntArray.put(R$layout.activity_offertask_layout, 19);
        sparseIntArray.put(R$layout.activity_read, 20);
        sparseIntArray.put(R$layout.activity_read_history, 21);
        sparseIntArray.put(R$layout.activity_redeem_vip_layout, 22);
        sparseIntArray.put(R$layout.activity_reserve_tomorrow_gold_layout, 23);
        sparseIntArray.put(R$layout.activity_search_data_binding, 24);
        sparseIntArray.put(R$layout.activity_setting_layout, 25);
        sparseIntArray.put(R$layout.activity_short_video_layout, 26);
        sparseIntArray.put(R$layout.activity_splash, 27);
        sparseIntArray.put(R$layout.activity_task, 28);
        sparseIntArray.put(R$layout.activity_user_info_layout, 29);
        sparseIntArray.put(R$layout.activity_video_info_layout, 30);
        sparseIntArray.put(R$layout.activity_video_layout, 31);
        sparseIntArray.put(R$layout.activity_vip_sub_layout, 32);
        sparseIntArray.put(R$layout.activity_word_collect_task_layout, 33);
        sparseIntArray.put(R$layout.dialog_grab_check_in_revive_layout, 34);
        sparseIntArray.put(R$layout.dialog_grab_check_in_success_layout, 35);
        sparseIntArray.put(R$layout.dialog_grab_go_watch_layout, 36);
        sparseIntArray.put(R$layout.dialog_grab_invest_in_success_layout, 37);
        sparseIntArray.put(R$layout.dialog_grab_invest_point_layout, 38);
        sparseIntArray.put(R$layout.dialog_grab_miss_chance_layout, 39);
        sparseIntArray.put(R$layout.dialog_grab_revive_success_layout, 40);
        sparseIntArray.put(R$layout.dialog_grab_shared_success_layout, 41);
        sparseIntArray.put(R$layout.dialog_home_read_more, 42);
        sparseIntArray.put(R$layout.dialog_home_read_video_more, 43);
        sparseIntArray.put(R$layout.dialog_select_resolution_layout, 44);
        sparseIntArray.put(R$layout.facebook_login_activity_layout, 45);
        sparseIntArray.put(R$layout.fragment_all_follow_layout, 46);
        sparseIntArray.put(R$layout.fragment_author_follow, 47);
        sparseIntArray.put(R$layout.fragment_book_city, 48);
        sparseIntArray.put(R$layout.fragment_book_rack, 49);
        sparseIntArray.put(R$layout.fragment_card_record, 50);
        sparseIntArray.put(R$layout.fragment_email_find_layout, 51);
        sparseIntArray.put(R$layout.fragment_email_login_layout, 52);
        sparseIntArray.put(R$layout.fragment_email_regist_layout, 53);
        sparseIntArray.put(R$layout.fragment_email_regist_or_resetpwd_success_layout, 54);
        sparseIntArray.put(R$layout.fragment_email_reset_password_layout, 55);
        sparseIntArray.put(R$layout.fragment_error_rewarded_vote_layout, 56);
        sparseIntArray.put(R$layout.fragment_facebook_google_login, 57);
        sparseIntArray.put(R$layout.fragment_grab_points_record_layout, 58);
        sparseIntArray.put(R$layout.fragment_home_book, 59);
        sparseIntArray.put(R$layout.fragment_invite_task_layout, 60);
        sparseIntArray.put(R$layout.fragment_me, 61);
        sparseIntArray.put(R$layout.fragment_offer_task_layout, 62);
        sparseIntArray.put(R$layout.fragment_paragraph_recommend, 63);
        sparseIntArray.put(R$layout.fragment_playlet_comment_layout, 64);
        sparseIntArray.put(R$layout.fragment_rank, 65);
        sparseIntArray.put(R$layout.fragment_recommend_novel, 66);
        sparseIntArray.put(R$layout.fragment_short_video_layout, 67);
        sparseIntArray.put(R$layout.fragment_tab_follow, 68);
        sparseIntArray.put(R$layout.fragment_taskcenter_layout, 69);
        sparseIntArray.put(R$layout.fragment_type_novel, 70);
        sparseIntArray.put(R$layout.fragment_view_history, 71);
        sparseIntArray.put(R$layout.frg_my_comment_layout, 72);
        sparseIntArray.put(R$layout.frg_web_page_layout, 73);
        sparseIntArray.put(R$layout.home_my_column_layout, 74);
        sparseIntArray.put(R$layout.item_collect_card_record_layout, 75);
        sparseIntArray.put(R$layout.item_collect_card_record_no_open, 76);
        sparseIntArray.put(R$layout.item_collect_card_record_open, 77);
        sparseIntArray.put(R$layout.item_follow_type_layout, 78);
        sparseIntArray.put(R$layout.item_home_book, 79);
        sparseIntArray.put(R$layout.item_home_read_share, 80);
        sparseIntArray.put(R$layout.item_home_short_video, 81);
        sparseIntArray.put(R$layout.item_home_video, 82);
        sparseIntArray.put(R$layout.item_hot_book_list_layout, 83);
        sparseIntArray.put(R$layout.item_hot_comment_layout, 84);
        sparseIntArray.put(R$layout.item_my_novel_comment_layout, 85);
        sparseIntArray.put(R$layout.item_search_book_by_keyword, 86);
        sparseIntArray.put(R$layout.item_taskcenter_read_book_point_box_layout, 87);
        sparseIntArray.put(R$layout.item_taskcenter_read_book_video_point_box_layout, 88);
        sparseIntArray.put(R$layout.item_taskcenter_read_book_video_point_layout, 89);
        sparseIntArray.put(R$layout.item_taskcenter_read_earn_point_layout, 90);
        sparseIntArray.put(R$layout.item_taskcenter_shiwan_task_earn_point_layout, 91);
        sparseIntArray.put(R$layout.language_choose_layout, 92);
        sparseIntArray.put(R$layout.layout_only_recycle, 93);
        sparseIntArray.put(R$layout.layout_viewpager2_item, 94);
        sparseIntArray.put(R$layout.view_grab_point_empty_data_layout, 95);
        sparseIntArray.put(R$layout.view_grab_point_his_data_layout, 96);
        sparseIntArray.put(R$layout.view_grab_point_top_data_layout, 97);
        sparseIntArray.put(R$layout.view_grab_points_next_one_layout, 98);
        sparseIntArray.put(R$layout.view_grab_points_next_super_layout, 99);
        sparseIntArray.put(R$layout.view_grab_points_next_three_layout, 100);
        sparseIntArray.put(R$layout.view_grab_points_next_two_layout, 101);
        sparseIntArray.put(R$layout.view_grab_user_layout, 102);
        sparseIntArray.put(R$layout.view_item_author_recommend, 103);
        sparseIntArray.put(R$layout.view_receive_card, 104);
        sparseIntArray.put(R$layout.view_send_card_num, 105);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List collectDependencies() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.chad.library.DataBinderMapperImpl());
        arrayList.add(new com.drake.brv.DataBinderMapperImpl());
        arrayList.add(new com.dylanc.viewbinding.DataBinderMapperImpl());
        arrayList.add(new com.dylanc.viewbinding.base.DataBinderMapperImpl());
        arrayList.add(new com.dylanc.viewbinding.nonreflection.DataBinderMapperImpl());
        arrayList.add(new com.example.mvvm.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        return (String) IL1Iii.f28219IL1Iii.get(i);
    }

    public final ViewDataBinding I1I(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        switch (i) {
            case 101:
                if ("layout/view_grab_points_next_two_layout_0".equals(obj)) {
                    return new ViewGrabPointsNextTwoLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_points_next_two_layout is invalid. Received: " + obj);
            case 102:
                if ("layout/view_grab_user_layout_0".equals(obj)) {
                    return new ViewGrabUserLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_grab_user_layout is invalid. Received: " + obj);
            case 103:
                if ("layout/view_item_author_recommend_0".equals(obj)) {
                    return new ViewItemAuthorRecommendBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_item_author_recommend is invalid. Received: " + obj);
            case 104:
                if ("layout/view_receive_card_0".equals(obj)) {
                    return new ViewReceiveCardBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_receive_card is invalid. Received: " + obj);
            case 105:
                if ("layout/view_send_card_num_0".equals(obj)) {
                    return new ViewSendCardNumBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for view_send_card_num is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || f28218IL1Iii.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}

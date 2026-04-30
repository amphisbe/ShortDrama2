package com.novelah.widget.videodragview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ViewDragControlLayoutBinding;
import com.novelah.widget.videodragview.VideoDragView;
import com.ruite.ad.utils.ScreenUtils;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/novelah/widget/videodragview/DragControlView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/novelah/storyon/databinding/ViewDragControlLayoutBinding;", "initView", "", "setState", "state", "setNowPlayItemByHome", "guessLikeNovelsResp", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "setQueryReadRewardResp", "bean", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", b.b0, "Lcom/novelah/key/EarnPointTaskPosition;", "setNowPlayItem", "Lcom/novelah/net/response/DetailShortSeriesResp;", "saveOverlapState", "isOverlap", "", "getOverlapState", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DragControlView extends RelativeLayout {
    private ViewDragControlLayoutBinding binding;

    @NotNull
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragControlView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }

    private final boolean getOverlapState() {
        return MMKVUtils.INSTANCE.getBoolean(SpKeyConstantKt.OPERATE_VIDEO_DRAG_STATE, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveOverlapState(boolean isOverlap) {
        MMKVUtils.INSTANCE.putBoolean(SpKeyConstantKt.OPERATE_VIDEO_DRAG_STATE, isOverlap);
    }

    public final void setNowPlayItem(@Nullable DetailShortSeriesResp bean) {
        ViewDragControlLayoutBinding viewDragControlLayoutBinding = this.binding;
        if (viewDragControlLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewDragControlLayoutBinding = null;
        }
        viewDragControlLayoutBinding.f12786L11.setNowPlayItem(bean);
    }

    public final void setNowPlayItemByHome(@NotNull GuessLikeNovelsResp guessLikeNovelsResp) {
        Intrinsics.checkNotNullParameter(guessLikeNovelsResp, "guessLikeNovelsResp");
        ViewDragControlLayoutBinding viewDragControlLayoutBinding = this.binding;
        if (viewDragControlLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewDragControlLayoutBinding = null;
        }
        viewDragControlLayoutBinding.f12786L11.setNowPlayItemByHome(guessLikeNovelsResp);
    }

    public final void setQueryReadRewardResp(@Nullable QueryReadRewardResp bean, @NotNull EarnPointTaskPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        ViewDragControlLayoutBinding viewDragControlLayoutBinding = this.binding;
        if (viewDragControlLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewDragControlLayoutBinding = null;
        }
        viewDragControlLayoutBinding.f12786L11.setQueryReadRewardResp(bean, position);
        if (bean != null) {
            setVisibility(bean.getExistTask() == 1 ? 0 : 4);
        }
    }

    public final void setState(int state) {
        ViewDragControlLayoutBinding viewDragControlLayoutBinding = this.binding;
        if (viewDragControlLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewDragControlLayoutBinding = null;
        }
        viewDragControlLayoutBinding.f12786L11.setState(state);
    }

    private final void initView(final Context context) {
        int i;
        this.binding = ViewDragControlLayoutBinding.bind(LayoutInflater.from(context).inflate(R$layout.view_drag_control_layout, (ViewGroup) this, true));
        boolean overlapState = getOverlapState();
        ViewDragControlLayoutBinding viewDragControlLayoutBinding = this.binding;
        ViewDragControlLayoutBinding viewDragControlLayoutBinding2 = null;
        if (viewDragControlLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            viewDragControlLayoutBinding = null;
        }
        VideoDragView videoDragView = viewDragControlLayoutBinding.f12787LlIl;
        Resources resources = getResources();
        if (overlapState) {
            i = 2131165654;
        } else {
            i = 2131165619;
        }
        videoDragView.IL1Iii(resources.getDimensionPixelSize(i), ScreenUtils.getDeviceHeight(context) - getResources().getDimensionPixelSize(2131165712), 0, 0);
        if (overlapState) {
            ViewDragControlLayoutBinding viewDragControlLayoutBinding3 = this.binding;
            if (viewDragControlLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                viewDragControlLayoutBinding3 = null;
            }
            viewDragControlLayoutBinding3.f12787LlIl.setVisibility(0);
            ViewDragControlLayoutBinding viewDragControlLayoutBinding4 = this.binding;
            if (viewDragControlLayoutBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                viewDragControlLayoutBinding4 = null;
            }
            viewDragControlLayoutBinding4.f12786L11.setOverlapState(true);
        } else {
            ViewDragControlLayoutBinding viewDragControlLayoutBinding5 = this.binding;
            if (viewDragControlLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                viewDragControlLayoutBinding5 = null;
            }
            viewDragControlLayoutBinding5.f12787LlIl.setVisibility(0);
            ViewDragControlLayoutBinding viewDragControlLayoutBinding6 = this.binding;
            if (viewDragControlLayoutBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                viewDragControlLayoutBinding6 = null;
            }
            viewDragControlLayoutBinding6.f12786L11.setOverlapState(false);
        }
        ViewDragControlLayoutBinding viewDragControlLayoutBinding7 = this.binding;
        if (viewDragControlLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            viewDragControlLayoutBinding2 = viewDragControlLayoutBinding7;
        }
        viewDragControlLayoutBinding2.f12787LlIl.setVideoDragViewListener(new VideoDragView.IL1Iii() { // from class: com.novelah.widget.videodragview.DragControlView.initView.1
            @Override // com.novelah.widget.videodragview.VideoDragView.IL1Iii
            public /* bridge */ /* synthetic */ void onDragGone(View view, Boolean bool, float f, float f2) {
                onDragGone(view, bool.booleanValue(), f, f2);
            }

            @Override // com.novelah.widget.videodragview.VideoDragView.IL1Iii
            public /* bridge */ /* synthetic */ void onDragOverlapBottom(View view, Boolean bool) {
                onDragOverlapBottom(view, bool.booleanValue());
            }

            @Override // com.novelah.widget.videodragview.VideoDragView.IL1Iii
            public void onDragTouchDown(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // com.novelah.widget.videodragview.VideoDragView.IL1Iii
            public void onDragCanShowBottom(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ViewDragControlLayoutBinding viewDragControlLayoutBinding8 = DragControlView.this.binding;
                if (viewDragControlLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    viewDragControlLayoutBinding8 = null;
                }
                viewDragControlLayoutBinding8.f12789.setVisibility(0);
            }

            public void onDragGone(View view, boolean isOverlap, float oldX, float oldY) {
                Intrinsics.checkNotNullParameter(view, "view");
                ViewDragControlLayoutBinding viewDragControlLayoutBinding8 = null;
                if (isOverlap) {
                    DragControlView.this.saveOverlapState(isOverlap);
                    ViewDragControlLayoutBinding viewDragControlLayoutBinding9 = DragControlView.this.binding;
                    if (viewDragControlLayoutBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        viewDragControlLayoutBinding9 = null;
                    }
                    viewDragControlLayoutBinding9.f12787LlIl.setVisibility(4);
                    LogUtil.INSTANCE.e("DragControlView", "oldX=" + oldX);
                    if (DragControlView.this.getLayoutDirection() == 1) {
                        if (oldX < 200.0f) {
                            ViewDragControlLayoutBinding viewDragControlLayoutBinding10 = DragControlView.this.binding;
                            if (viewDragControlLayoutBinding10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                viewDragControlLayoutBinding10 = null;
                            }
                            viewDragControlLayoutBinding10.f12787LlIl.IL1Iii(DragControlView.this.getResources().getDimensionPixelSize(2131165654), ScreenUtils.getDeviceHeight(context) - DragControlView.this.getResources().getDimensionPixelSize(2131165712), 0, 0);
                            ViewDragControlLayoutBinding viewDragControlLayoutBinding11 = DragControlView.this.binding;
                            if (viewDragControlLayoutBinding11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                viewDragControlLayoutBinding11 = null;
                            }
                            viewDragControlLayoutBinding11.f12786L11.setOverlapState(true);
                            ViewDragControlLayoutBinding viewDragControlLayoutBinding12 = DragControlView.this.binding;
                            if (viewDragControlLayoutBinding12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                viewDragControlLayoutBinding12 = null;
                            }
                            viewDragControlLayoutBinding12.f12787LlIl.setVisibility(0);
                        } else {
                            ViewDragControlLayoutBinding viewDragControlLayoutBinding13 = DragControlView.this.binding;
                            if (viewDragControlLayoutBinding13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                viewDragControlLayoutBinding13 = null;
                            }
                            viewDragControlLayoutBinding13.f12787LlIl.IL1Iii(DragControlView.this.getResources().getDimensionPixelSize(2131165407), ScreenUtils.getDeviceHeight(context) - DragControlView.this.getResources().getDimensionPixelSize(2131165712), 0, 0);
                            ViewDragControlLayoutBinding viewDragControlLayoutBinding14 = DragControlView.this.binding;
                            if (viewDragControlLayoutBinding14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                viewDragControlLayoutBinding14 = null;
                            }
                            viewDragControlLayoutBinding14.f12786L11.setOverlapState(true);
                            ViewDragControlLayoutBinding viewDragControlLayoutBinding15 = DragControlView.this.binding;
                            if (viewDragControlLayoutBinding15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                viewDragControlLayoutBinding15 = null;
                            }
                            viewDragControlLayoutBinding15.f12787LlIl.setVisibility(0);
                        }
                    } else if (oldX < 200.0f) {
                        ViewDragControlLayoutBinding viewDragControlLayoutBinding16 = DragControlView.this.binding;
                        if (viewDragControlLayoutBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            viewDragControlLayoutBinding16 = null;
                        }
                        viewDragControlLayoutBinding16.f12787LlIl.IL1Iii(DragControlView.this.getResources().getDimensionPixelSize(2131165407), ScreenUtils.getDeviceHeight(context) - DragControlView.this.getResources().getDimensionPixelSize(2131165712), 0, 0);
                        ViewDragControlLayoutBinding viewDragControlLayoutBinding17 = DragControlView.this.binding;
                        if (viewDragControlLayoutBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            viewDragControlLayoutBinding17 = null;
                        }
                        viewDragControlLayoutBinding17.f12786L11.setOverlapState(true);
                        ViewDragControlLayoutBinding viewDragControlLayoutBinding18 = DragControlView.this.binding;
                        if (viewDragControlLayoutBinding18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            viewDragControlLayoutBinding18 = null;
                        }
                        viewDragControlLayoutBinding18.f12787LlIl.setVisibility(0);
                    } else {
                        ViewDragControlLayoutBinding viewDragControlLayoutBinding19 = DragControlView.this.binding;
                        if (viewDragControlLayoutBinding19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            viewDragControlLayoutBinding19 = null;
                        }
                        viewDragControlLayoutBinding19.f12787LlIl.IL1Iii(DragControlView.this.getResources().getDimensionPixelSize(2131165654), ScreenUtils.getDeviceHeight(context) - DragControlView.this.getResources().getDimensionPixelSize(2131165712), 0, 0);
                        ViewDragControlLayoutBinding viewDragControlLayoutBinding20 = DragControlView.this.binding;
                        if (viewDragControlLayoutBinding20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            viewDragControlLayoutBinding20 = null;
                        }
                        viewDragControlLayoutBinding20.f12786L11.setOverlapState(true);
                        ViewDragControlLayoutBinding viewDragControlLayoutBinding21 = DragControlView.this.binding;
                        if (viewDragControlLayoutBinding21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            viewDragControlLayoutBinding21 = null;
                        }
                        viewDragControlLayoutBinding21.f12787LlIl.setVisibility(0);
                    }
                } else {
                    view.setVisibility(0);
                }
                ViewDragControlLayoutBinding viewDragControlLayoutBinding22 = DragControlView.this.binding;
                if (viewDragControlLayoutBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    viewDragControlLayoutBinding8 = viewDragControlLayoutBinding22;
                }
                viewDragControlLayoutBinding8.f12789.setVisibility(4);
            }

            public void onDragOverlapBottom(View view, boolean isOverlap) {
                Intrinsics.checkNotNullParameter(view, "view");
                ViewDragControlLayoutBinding viewDragControlLayoutBinding8 = DragControlView.this.binding;
                if (viewDragControlLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    viewDragControlLayoutBinding8 = null;
                }
                viewDragControlLayoutBinding8.f12789.setBackground(ContextCompat.getDrawable(context, isOverlap ? R$drawable.bg_bottom_2d : R$drawable.bg_bottom_1c));
            }

            @Override // com.novelah.widget.videodragview.VideoDragView.IL1Iii
            public void onDragShowAll(View view) {
                DragControlView.this.saveOverlapState(false);
                ViewDragControlLayoutBinding viewDragControlLayoutBinding8 = DragControlView.this.binding;
                if (viewDragControlLayoutBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    viewDragControlLayoutBinding8 = null;
                }
                viewDragControlLayoutBinding8.f12786L11.setOverlapState(false);
            }
        });
        setVisibility(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragControlView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragControlView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }
}

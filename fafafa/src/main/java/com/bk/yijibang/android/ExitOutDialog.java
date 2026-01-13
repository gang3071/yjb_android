package com.bk.wzrjcsdrz.android;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;


public class ExitOutDialog extends Dialog {


    private boolean needPadding = true;
    private boolean isGlobalDialog = false;

    protected TextView mLeftBtn;

    protected TextView mRightBtn;
    private View.OnClickListener mLeftListener;
    private View.OnClickListener mRightListener;
    private ImageView coloseIv;
    private TextView titleTv;


    private Context mContext;
    String tilte ="";

    OnToToastListener onToLoginListener;
    String  leftString = "";
    String rightString = "";
    public interface OnToToastListener {
        void checkAudio();
    }
    public void setOnToVipListener(OnToToastListener onNextCallListener) {
        this.onToLoginListener = onNextCallListener;
    }


    public ExitOutDialog(Context context) {
        super(context, R.style.MaterialDesignDialog1);
        this.mContext = context;
    }
    public ExitOutDialog(Context context, String title) {
        super(context, R.style.MaterialDesignDialog1);
        this.mContext = context;
        this.tilte = title;
    }

    public ExitOutDialog(Context context, String title, String leftString, String rightString) {
        super(context, R.style.MaterialDesignDialog1);
        this.mContext = context;
        this.tilte = title;
        this.leftString = leftString;
        this.rightString = rightString;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_exit_out);
        coloseIv = (ImageView) findViewById(R.id.colose_iv);

        titleTv = (TextView) findViewById(R.id.title_tv);

        mLeftBtn = findViewById(R.id.left_btn);

        if (mLeftListener != null) {
            mLeftBtn.setOnClickListener(mLeftListener);
        }

        mRightBtn = findViewById(R.id.right_btn);
        if (mRightListener != null) {
            mRightBtn.setOnClickListener(mRightListener);
        }
        if(!TextUtils.isEmpty(tilte)){
            titleTv.setText(tilte);
        }
        if(!TextUtils.isEmpty(leftString)){
            mLeftBtn.setText(leftString);
        }

        if(!TextUtils.isEmpty(rightString)){
            mRightBtn.setText(rightString);
        }


        coloseIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                musicServer.playOne(getContext(), RawUtils.getRaw("guanbi"));
                dismiss();
            }
        });
//        AnimUtil.setAnimViews(mLeftBtn,mRightBtn,coloseIv);


        Window window = getWindow();
        WindowManager.LayoutParams wlp = window.getAttributes();
        wlp.gravity = Gravity.CENTER;
        wlp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        wlp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        window.setAttributes(wlp);
    }


    public void setLeftButton(View.OnClickListener listener) {
        mLeftListener = listener;
    }



    public void setRightButton( View.OnClickListener listener) {
        mRightListener = listener;
    }

}

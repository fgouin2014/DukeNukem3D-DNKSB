package com.appybuilder.utils.dialogs;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.appybuilder.utils.dialog.R;

/* JADX INFO: loaded from: classes.dex */
public class FancyAlertDialog {
    private Activity activity;
    private Animation animation;
    private int bgColor;
    private FancyAlertDialogListener cListener;
    private boolean cancel;
    private String cancelBtnText;
    private int icon;
    private String message;
    private int nBtnColor;
    private FancyAlertDialogListener nListener;
    private String negativeBtnText;
    private int pBtnColor;
    private FancyAlertDialogListener pListener;
    private String positiveBtnText;
    private String title;
    private Icon titleBitmapVisibility;
    private Icon visibility;

    private FancyAlertDialog(Builder builder) {
        this.title = builder.title;
        this.message = builder.message;
        this.activity = builder.activity;
        this.icon = builder.icon;
        this.animation = builder.animation;
        this.visibility = builder.visibility;
        this.titleBitmapVisibility = builder.titleBitmapVisibility;
        this.pListener = builder.pListener;
        this.nListener = builder.nListener;
        this.cListener = builder.cListener;
        this.positiveBtnText = builder.positiveBtnText;
        this.negativeBtnText = builder.negativeBtnText;
        this.cancelBtnText = builder.cancelBtnText;
        this.pBtnColor = builder.pBtnColor;
        this.nBtnColor = builder.nBtnColor;
        this.bgColor = builder.bgColor;
        this.cancel = builder.cancel;
    }

    public static class Builder {
        private Activity activity;
        private Animation animation;
        private int bgColor;
        private int cBtnColor;
        private FancyAlertDialogListener cListener;
        private boolean cancel;
        private String cancelBtnText;
        private int icon;
        private boolean linkify;
        private String message;
        private int nBtnColor;
        private FancyAlertDialogListener nListener;
        private String negativeBtnText;
        private int pBtnColor;
        private FancyAlertDialogListener pListener;
        private String positiveBtnText;
        private String title;
        private Bitmap titleBitmap = null;
        private Icon titleBitmapVisibility;
        private Icon visibility;

        public Builder(Activity activity) {
            this.activity = activity;
        }

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setBackgroundColor(int bgColor) {
            this.bgColor = bgColor;
            return this;
        }

        public Builder setMessage(String message) {
            this.message = message;
            return this;
        }

        public Builder setPositiveBtnText(String positiveBtnText) {
            this.positiveBtnText = positiveBtnText;
            return this;
        }

        public Builder setCancelBtnText(String cancelBtnText) {
            this.cancelBtnText = cancelBtnText;
            return this;
        }

        public Builder setPositiveBtnBackground(int pBtnColor) {
            this.pBtnColor = pBtnColor;
            return this;
        }

        public Builder setNegativeBtnText(String negativeBtnText) {
            this.negativeBtnText = negativeBtnText;
            return this;
        }

        public Builder setNegativeBtnBackground(int nBtnColor) {
            this.nBtnColor = nBtnColor;
            return this;
        }

        public Builder setIcon(int icon, Icon visibility) {
            this.icon = icon;
            this.visibility = visibility;
            return this;
        }

        public Builder setImageBitmap(Bitmap bitmap, Icon visibility) {
            this.titleBitmap = bitmap;
            this.titleBitmapVisibility = visibility;
            return this;
        }

        public Builder setAnimation(Animation animation) {
            this.animation = animation;
            return this;
        }

        public Builder OnPositiveClicked(FancyAlertDialogListener pListener) {
            this.pListener = pListener;
            return this;
        }

        public Builder OnNegativeClicked(FancyAlertDialogListener nListener) {
            this.nListener = nListener;
            return this;
        }

        public Builder OnCancelClicked(FancyAlertDialogListener cListener) {
            this.cListener = cListener;
            return this;
        }

        public Builder isCancellable(boolean cancel) {
            this.cancel = cancel;
            return this;
        }

        public Builder isLinkify(boolean enabled) {
            this.linkify = enabled;
            return this;
        }

        public FancyAlertDialog build() {
            final Dialog dialog;
            if (this.animation == Animation.POP) {
                dialog = new Dialog(this.activity, R.style.PopTheme);
            } else if (this.animation == Animation.SIDE_RIGHT) {
                dialog = new Dialog(this.activity, R.style.SideTheme);
            } else if (this.animation == Animation.SLIDE) {
                dialog = new Dialog(this.activity, R.style.SlideTheme);
            } else if (this.animation == Animation.SIDE_LEFT) {
                dialog = new Dialog(this.activity, R.style.SideThemeLeft);
            } else {
                dialog = new Dialog(this.activity);
            }
            dialog.requestWindowFeature(1);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            dialog.setCancelable(this.cancel);
            dialog.setContentView(R.layout.alertdialog2);
            View view = dialog.findViewById(R.id.background);
            TextView title1 = (TextView) dialog.findViewById(R.id.title);
            TextView message1 = (TextView) dialog.findViewById(R.id.message);
            message1.setMovementMethod(LinkMovementMethod.getInstance());
            ImageView iconImg = (ImageView) dialog.findViewById(R.id.icon);
            TextView nBtn = (TextView) dialog.findViewById(R.id.negativeBtn);
            TextView pBtn = (TextView) dialog.findViewById(R.id.positiveBtn);
            title1.setText(this.title);
            SpannableString spannableString = FancyAlertDialog.stringToHTML(this.message);
            if (this.linkify) {
                Linkify.addLinks(spannableString, 15);
            }
            message1.setText(spannableString);
            if (this.positiveBtnText != null) {
                pBtn.setText(this.positiveBtnText);
            }
            if (this.negativeBtnText != null) {
                nBtn.setText(this.negativeBtnText);
            }
            if (this.titleBitmapVisibility == Icon.Visible) {
                Bitmap scaledBitmap = FancyAlertDialog.scaleDown(this.titleBitmap, 150, true);
                iconImg.setImageBitmap(scaledBitmap);
                iconImg.setVisibility(0);
            } else {
                iconImg.setVisibility(8);
            }
            if (this.bgColor != 0) {
                view.setBackgroundColor(this.bgColor);
            }
            if (this.pListener != null) {
                pBtn.setOnClickListener(new View.OnClickListener() { // from class: com.appybuilder.utils.dialogs.FancyAlertDialog.Builder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Builder.this.pListener.OnClick();
                        dialog.dismiss();
                    }
                });
            } else {
                pBtn.setOnClickListener(new View.OnClickListener() { // from class: com.appybuilder.utils.dialogs.FancyAlertDialog.Builder.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        dialog.dismiss();
                    }
                });
            }
            if (this.nListener != null) {
                nBtn.setVisibility(0);
                nBtn.setOnClickListener(new View.OnClickListener() { // from class: com.appybuilder.utils.dialogs.FancyAlertDialog.Builder.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Builder.this.nListener.OnClick();
                        dialog.dismiss();
                    }
                });
            }
            dialog.show();
            return new FancyAlertDialog(this);
        }

        public FancyAlertDialog buildOneButton() {
            final Dialog dialog;
            if (this.animation == Animation.POP) {
                dialog = new Dialog(this.activity, R.style.PopTheme);
            } else if (this.animation == Animation.SIDE_RIGHT) {
                dialog = new Dialog(this.activity, R.style.SideTheme);
            } else if (this.animation == Animation.SLIDE) {
                dialog = new Dialog(this.activity, R.style.SlideTheme);
            } else if (this.animation == Animation.SIDE_LEFT) {
                dialog = new Dialog(this.activity, R.style.SideThemeLeft);
            } else {
                dialog = new Dialog(this.activity);
            }
            dialog.requestWindowFeature(1);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            dialog.setCancelable(this.cancel);
            dialog.setContentView(R.layout.one_button);
            View view = dialog.findViewById(R.id.background);
            TextView title1 = (TextView) dialog.findViewById(R.id.title);
            TextView message1 = (TextView) dialog.findViewById(R.id.message);
            message1.setMovementMethod(LinkMovementMethod.getInstance());
            ImageView iconImg = (ImageView) dialog.findViewById(R.id.icon);
            TextView pBtn = (TextView) dialog.findViewById(R.id.positiveBtn);
            title1.setText(this.title);
            SpannableString spannableString = FancyAlertDialog.stringToHTML(this.message);
            Linkify.addLinks(spannableString, 15);
            message1.setText(spannableString);
            if (this.positiveBtnText != null) {
                pBtn.setText(this.positiveBtnText);
            }
            if (this.titleBitmap != null) {
                Bitmap scaledBitmap = FancyAlertDialog.scaleDown(this.titleBitmap, 150, true);
                iconImg.setImageBitmap(scaledBitmap);
                iconImg.setVisibility(0);
            } else {
                iconImg.setVisibility(8);
            }
            if (this.bgColor != 0) {
                view.setBackgroundColor(this.bgColor);
            }
            if (this.pListener != null) {
                pBtn.setOnClickListener(new View.OnClickListener() { // from class: com.appybuilder.utils.dialogs.FancyAlertDialog.Builder.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Builder.this.pListener.OnClick();
                        dialog.dismiss();
                    }
                });
            } else {
                pBtn.setOnClickListener(new View.OnClickListener() { // from class: com.appybuilder.utils.dialogs.FancyAlertDialog.Builder.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        dialog.dismiss();
                    }
                });
            }
            dialog.show();
            return new FancyAlertDialog(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SpannableString stringToHTML(String message) {
        return new SpannableString(Html.fromHtml(message));
    }

    public static Bitmap scaleDown(Bitmap realImage, float maxImageSize, boolean filter) {
        float ratio = Math.min(maxImageSize / realImage.getWidth(), maxImageSize / realImage.getHeight());
        int width = Math.round(realImage.getWidth() * ratio);
        int height = Math.round(realImage.getHeight() * ratio);
        Bitmap newBitmap = Bitmap.createScaledBitmap(realImage, width, height, filter);
        return newBitmap;
    }
}

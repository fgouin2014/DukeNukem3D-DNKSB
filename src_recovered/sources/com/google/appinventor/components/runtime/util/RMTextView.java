package com.google.appinventor.components.runtime.util;

import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.google.appinventor.components.runtime.Component;

/* JADX INFO: loaded from: classes.dex */
public class RMTextView extends TextView {
    private static final boolean DEFAULT_SHOW_TRIM_EXPANDED_TEXT = true;
    private static final int DEFAULT_TRIM_LENGTH = 240;
    private static final int DEFAULT_TRIM_LINES = 2;
    private static final String ELLIPSIZE = "... ";
    private static final int INVALID_END_INDEX = -1;
    private static final int TRIM_MODE_LENGTH = 1;
    private static final int TRIM_MODE_LINES = 0;
    private TextView.BufferType bufferType;
    private int colorClickableText;
    private int lineEndIndex;
    private boolean readMore;
    private boolean showTrimExpandedText;
    private CharSequence text;
    private CharSequence trimCollapsedText;
    private CharSequence trimExpandedText;
    private int trimLength;
    private int trimLines;
    private int trimMode;
    private ReadMoreClickableSpan viewMoreSpan;

    public RMTextView(Context context) {
        super(context);
        this.readMore = true;
        this.trimLength = DEFAULT_TRIM_LENGTH;
        this.trimCollapsedText = "Read More";
        this.trimExpandedText = "no see";
        this.trimLines = 2;
        this.colorClickableText = Component.COLOR_BLUE;
        this.showTrimExpandedText = true;
        this.trimMode = 0;
        this.viewMoreSpan = new ReadMoreClickableSpan();
        onGlobalLayoutLineEndIndex();
        setText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText() {
        super.setText(getDisplayableText(), this.bufferType);
        setMovementMethod(LinkMovementMethod.getInstance());
        setHighlightColor(0);
    }

    private CharSequence getDisplayableText() {
        return getTrimmedText(this.text);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        this.text = text;
        this.bufferType = type;
        setText();
    }

    private CharSequence getTrimmedText(CharSequence text) {
        if (this.trimMode == 1 && text != null && text.length() > this.trimLength) {
            if (this.readMore) {
                return updateCollapsedText();
            }
            return updateExpandedText();
        }
        if (this.trimMode == 0 && text != null && this.lineEndIndex > 0) {
            if (this.readMore) {
                if (getLayout().getLineCount() > this.trimLines) {
                    return updateCollapsedText();
                }
                return text;
            }
            return updateExpandedText();
        }
        return text;
    }

    private CharSequence updateCollapsedText() {
        int trimEndIndex = this.text.length();
        switch (this.trimMode) {
            case 0:
                trimEndIndex = this.lineEndIndex - ((ELLIPSIZE.length() + this.trimCollapsedText.length()) + 1);
                if (trimEndIndex < 0) {
                    trimEndIndex = this.trimLength + 1;
                }
                break;
            case 1:
                trimEndIndex = this.trimLength + 1;
                break;
        }
        SpannableStringBuilder s = new SpannableStringBuilder(this.text, 0, trimEndIndex).append((CharSequence) ELLIPSIZE).append(this.trimCollapsedText);
        return addClickableSpan(s, this.trimCollapsedText);
    }

    private CharSequence updateExpandedText() {
        if (!this.showTrimExpandedText) {
            return this.text;
        }
        SpannableStringBuilder s = new SpannableStringBuilder(this.text, 0, this.text.length()).append(this.trimExpandedText);
        return addClickableSpan(s, this.trimExpandedText);
    }

    private CharSequence addClickableSpan(SpannableStringBuilder s, CharSequence trimText) {
        s.setSpan(this.viewMoreSpan, s.length() - trimText.length(), s.length(), 33);
        return s;
    }

    public void setTrimLength(int trimLength) {
        this.trimLength = trimLength;
        setText();
    }

    public void setColorClickableText(int colorClickableText) {
        this.colorClickableText = colorClickableText;
    }

    public void setTrimCollapsedText(CharSequence trimCollapsedText) {
        this.trimCollapsedText = trimCollapsedText;
    }

    public void setTrimExpandedText(CharSequence trimExpandedText) {
        this.trimExpandedText = trimExpandedText;
    }

    public void setTrimMode(int trimMode) {
        this.trimMode = trimMode;
    }

    public void setTrimLines(int trimLines) {
        this.trimLines = trimLines;
    }

    private class ReadMoreClickableSpan extends ClickableSpan {
        private ReadMoreClickableSpan() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            RMTextView.this.readMore = !RMTextView.this.readMore;
            RMTextView.this.setText();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            ds.setColor(RMTextView.this.colorClickableText);
        }
    }

    private void onGlobalLayoutLineEndIndex() {
        if (this.trimMode == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.appinventor.components.runtime.util.RMTextView.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    ViewTreeObserver obs = RMTextView.this.getViewTreeObserver();
                    if (Build.VERSION.SDK_INT >= 16) {
                        obs.removeOnGlobalLayoutListener(this);
                    } else {
                        obs.removeGlobalOnLayoutListener(this);
                    }
                    RMTextView.this.refreshLineEndIndex();
                    RMTextView.this.setText();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshLineEndIndex() {
        try {
            if (this.trimLines == 0) {
                this.lineEndIndex = getLayout().getLineEnd(0);
            } else if (this.trimLines > 0 && getLineCount() >= this.trimLines) {
                this.lineEndIndex = getLayout().getLineEnd(this.trimLines - 1);
            } else {
                this.lineEndIndex = -1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setReadMore(boolean readMore) {
        this.readMore = readMore;
        this.showTrimExpandedText = readMore;
        setText();
    }
}

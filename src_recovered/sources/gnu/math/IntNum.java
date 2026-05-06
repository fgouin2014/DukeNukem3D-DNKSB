package gnu.math;

import android.support.v7.internal.widget.ActivityChooserView;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class IntNum extends RatNum implements Externalizable {
    static final int maxFixNum = 1024;
    static final int minFixNum = -100;
    static final int numFixNum = 1125;
    static final IntNum[] smallFixNums = new IntNum[numFixNum];
    public int ival;
    public int[] words;

    static {
        int i = numFixNum;
        while (true) {
            i--;
            if (i >= 0) {
                smallFixNums[i] = new IntNum(i + minFixNum);
            } else {
                return;
            }
        }
    }

    public IntNum() {
    }

    public IntNum(int value) {
        this.ival = value;
    }

    public static IntNum make(int value) {
        return (value < minFixNum || value > 1024) ? new IntNum(value) : smallFixNums[value + 100];
    }

    public static final IntNum zero() {
        return smallFixNums[100];
    }

    public static final IntNum one() {
        return smallFixNums[101];
    }

    public static final IntNum ten() {
        return smallFixNums[110];
    }

    public static IntNum minusOne() {
        return smallFixNums[99];
    }

    public static IntNum make(long value) {
        if (value >= -100 && value <= 1024) {
            return smallFixNums[((int) value) + 100];
        }
        int i = (int) value;
        if (i == value) {
            return new IntNum(i);
        }
        IntNum result = alloc(2);
        result.ival = 2;
        result.words[0] = i;
        result.words[1] = (int) (value >> 32);
        return result;
    }

    public static IntNum asIntNumOrNull(Object value) {
        if (value instanceof IntNum) {
            return (IntNum) value;
        }
        if (value instanceof BigInteger) {
            return valueOf(value.toString(), 10);
        }
        if ((value instanceof Number) && ((value instanceof Integer) || (value instanceof Long) || (value instanceof Short) || (value instanceof Byte))) {
            return make(((Number) value).longValue());
        }
        return null;
    }

    public static IntNum makeU(long value) {
        if (value >= 0) {
            return make(value);
        }
        IntNum result = alloc(3);
        result.ival = 3;
        result.words[0] = (int) value;
        result.words[1] = (int) (value >> 32);
        result.words[2] = 0;
        return result;
    }

    public static IntNum make(int[] words, int len) {
        if (words == null) {
            return make(len);
        }
        int len2 = wordsNeeded(words, len);
        if (len2 <= 1) {
            return len2 == 0 ? zero() : make(words[0]);
        }
        IntNum num = new IntNum();
        num.words = words;
        num.ival = len2;
        return num;
    }

    public static IntNum make(int[] words) {
        return make(words, words.length);
    }

    public static IntNum alloc(int nwords) {
        if (nwords <= 1) {
            return new IntNum();
        }
        IntNum result = new IntNum();
        result.words = new int[nwords];
        return result;
    }

    public void realloc(int nwords) {
        if (nwords == 0) {
            if (this.words != null) {
                if (this.ival > 0) {
                    this.ival = this.words[0];
                }
                this.words = null;
                return;
            }
            return;
        }
        if (this.words == null || this.words.length < nwords || this.words.length > nwords + 2) {
            int[] new_words = new int[nwords];
            if (this.words == null) {
                new_words[0] = this.ival;
                this.ival = 1;
            } else {
                if (nwords < this.ival) {
                    this.ival = nwords;
                }
                System.arraycopy(this.words, 0, new_words, 0, this.ival);
            }
            this.words = new_words;
        }
    }

    @Override // gnu.math.RatNum
    public final IntNum numerator() {
        return this;
    }

    @Override // gnu.math.RatNum
    public final IntNum denominator() {
        return one();
    }

    @Override // gnu.math.RealNum
    public final boolean isNegative() {
        return (this.words == null ? this.ival : this.words[this.ival + (-1)]) < 0;
    }

    @Override // gnu.math.RealNum
    public int sign() {
        int n = this.ival;
        int[] w = this.words;
        if (w == null) {
            if (n > 0) {
                return 1;
            }
            return n < 0 ? -1 : 0;
        }
        int n2 = n - 1;
        int i = w[n2];
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        while (n2 != 0) {
            n2--;
            if (w[n2] != 0) {
                return 1;
            }
        }
        return 0;
    }

    public static int compare(IntNum x, IntNum y) {
        if (x.words == null && y.words == null) {
            if (x.ival < y.ival) {
                return -1;
            }
            return x.ival > y.ival ? 1 : 0;
        }
        boolean x_negative = x.isNegative();
        boolean y_negative = y.isNegative();
        if (x_negative != y_negative) {
            return !x_negative ? 1 : -1;
        }
        int x_len = x.words == null ? 1 : x.ival;
        int y_len = y.words == null ? 1 : y.ival;
        if (x_len != y_len) {
            return (x_len > y_len) == x_negative ? -1 : 1;
        }
        return MPN.cmp(x.words, y.words, x_len);
    }

    public static int compare(IntNum x, long y) {
        long x_word;
        if (x.words == null) {
            x_word = x.ival;
        } else {
            boolean x_negative = x.isNegative();
            boolean y_negative = y < 0;
            if (x_negative != y_negative) {
                return !x_negative ? 1 : -1;
            }
            int x_len = x.words == null ? 1 : x.ival;
            if (x_len == 1) {
                x_word = x.words[0];
            } else {
                if (x_len != 2) {
                    return !x_negative ? 1 : -1;
                }
                x_word = x.longValue();
            }
        }
        if (x_word < y) {
            return -1;
        }
        return x_word > y ? 1 : 0;
    }

    @Override // gnu.math.Complex, gnu.math.Quantity, gnu.math.Numeric
    public int compare(Object obj) {
        return obj instanceof IntNum ? compare(this, (IntNum) obj) : ((RealNum) obj).compareReversed(this);
    }

    public final boolean isOdd() {
        int low = this.words == null ? this.ival : this.words[0];
        return (low & 1) != 0;
    }

    @Override // gnu.math.RatNum, gnu.math.RealNum, gnu.math.Complex, gnu.math.Numeric
    public final boolean isZero() {
        return this.words == null && this.ival == 0;
    }

    public final boolean isOne() {
        return this.words == null && this.ival == 1;
    }

    public final boolean isMinusOne() {
        return this.words == null && this.ival == -1;
    }

    public static int wordsNeeded(int[] words, int len) {
        int i = len;
        if (i > 0) {
            i--;
            int word = words[i];
            if (word == -1) {
                while (i > 0) {
                    int word2 = words[i - 1];
                    if (word2 >= 0) {
                        break;
                    }
                    i--;
                    if (word2 != -1) {
                        break;
                    }
                }
            } else {
                while (word == 0 && i > 0) {
                    word = words[i - 1];
                    if (word < 0) {
                        break;
                    }
                    i--;
                }
            }
        }
        return i + 1;
    }

    public IntNum canonicalize() {
        if (this.words != null) {
            int iWordsNeeded = wordsNeeded(this.words, this.ival);
            this.ival = iWordsNeeded;
            if (iWordsNeeded <= 1) {
                if (this.ival == 1) {
                    this.ival = this.words[0];
                }
                this.words = null;
            }
        }
        if (this.words == null && this.ival >= minFixNum && this.ival <= 1024) {
            return smallFixNums[this.ival + 100];
        }
        return this;
    }

    public static final IntNum add(int x, int y) {
        return make(((long) x) + ((long) y));
    }

    public static IntNum add(IntNum x, int y) {
        if (x.words == null) {
            return add(x.ival, y);
        }
        IntNum result = new IntNum(0);
        result.setAdd(x, y);
        return result.canonicalize();
    }

    public void setAdd(IntNum x, int y) {
        if (x.words == null) {
            set(((long) x.ival) + ((long) y));
            return;
        }
        int len = x.ival;
        realloc(len + 1);
        long carry = y;
        for (int i = 0; i < len; i++) {
            long carry2 = carry + (((long) x.words[i]) & 4294967295L);
            this.words[i] = (int) carry2;
            carry = carry2 >> 32;
        }
        if (x.words[len - 1] < 0) {
            carry--;
        }
        this.words[len] = (int) carry;
        this.ival = wordsNeeded(this.words, len + 1);
    }

    public final void setAdd(int y) {
        setAdd(this, y);
    }

    public final void set(int y) {
        this.words = null;
        this.ival = y;
    }

    public final void set(long y) {
        int i = (int) y;
        if (i == y) {
            this.ival = i;
            this.words = null;
        } else {
            realloc(2);
            this.words[0] = i;
            this.words[1] = (int) (y >> 32);
            this.ival = 2;
        }
    }

    public final void set(int[] words, int length) {
        this.ival = length;
        this.words = words;
    }

    public final void set(IntNum y) {
        if (y.words == null) {
            set(y.ival);
        } else if (this != y) {
            realloc(y.ival);
            System.arraycopy(y.words, 0, this.words, 0, y.ival);
            this.ival = y.ival;
        }
    }

    public static IntNum add(IntNum x, IntNum y) {
        return add(x, y, 1);
    }

    public static IntNum sub(IntNum x, IntNum y) {
        return add(x, y, -1);
    }

    public static IntNum add(IntNum x, IntNum y, int k) {
        if (x.words == null && y.words == null) {
            return make((((long) k) * ((long) y.ival)) + ((long) x.ival));
        }
        if (k != 1) {
            if (k == -1) {
                y = neg(y);
            } else {
                y = times(y, make(k));
            }
        }
        if (x.words == null) {
            return add(y, x.ival);
        }
        if (y.words == null) {
            return add(x, y.ival);
        }
        if (y.ival > x.ival) {
            x = y;
            y = x;
        }
        IntNum result = alloc(x.ival + 1);
        int i = y.ival;
        long carry = MPN.add_n(result.words, x.words, y.words, i);
        long y_ext = y.words[i + (-1)] < 0 ? 4294967295L : 0L;
        while (i < x.ival) {
            long carry2 = carry + (((long) x.words[i]) & 4294967295L) + y_ext;
            result.words[i] = (int) carry2;
            carry = carry2 >>> 32;
            i++;
        }
        if (x.words[i - 1] < 0) {
            y_ext--;
        }
        result.words[i] = (int) (carry + y_ext);
        result.ival = i + 1;
        return result.canonicalize();
    }

    public static final IntNum times(int x, int y) {
        return make(((long) x) * ((long) y));
    }

    public static final IntNum times(IntNum x, int y) {
        boolean negative;
        if (y == 0) {
            return zero();
        }
        if (y != 1) {
            int[] xwords = x.words;
            int xlen = x.ival;
            if (xwords == null) {
                return make(((long) xlen) * ((long) y));
            }
            IntNum result = alloc(xlen + 1);
            if (xwords[xlen - 1] < 0) {
                negative = true;
                negate(result.words, xwords, xlen);
                xwords = result.words;
            } else {
                negative = false;
            }
            if (y < 0) {
                negative = !negative;
                y = -y;
            }
            result.words[xlen] = MPN.mul_1(result.words, xwords, xlen, y);
            result.ival = xlen + 1;
            if (negative) {
                result.setNegative();
            }
            return result.canonicalize();
        }
        return x;
    }

    public static final IntNum times(IntNum x, IntNum y) {
        boolean negative;
        int[] xwords;
        int[] ywords;
        if (y.words == null) {
            return times(x, y.ival);
        }
        if (x.words == null) {
            return times(y, x.ival);
        }
        int xlen = x.ival;
        int ylen = y.ival;
        if (x.isNegative()) {
            negative = true;
            xwords = new int[xlen];
            negate(xwords, x.words, xlen);
        } else {
            negative = false;
            xwords = x.words;
        }
        if (y.isNegative()) {
            negative = !negative;
            ywords = new int[ylen];
            negate(ywords, y.words, ylen);
        } else {
            ywords = y.words;
        }
        if (xlen < ylen) {
            int[] twords = xwords;
            xwords = ywords;
            ywords = twords;
            xlen = ylen;
            ylen = xlen;
        }
        IntNum result = alloc(xlen + ylen);
        MPN.mul(result.words, xwords, xlen, ywords, ylen);
        result.ival = xlen + ylen;
        if (negative) {
            result.setNegative();
        }
        return result.canonicalize();
    }

    public static void divide(long x, long y, IntNum quotient, IntNum remainder, int rounding_mode) {
        boolean xNegative;
        boolean yNegative;
        if (rounding_mode == 5) {
            rounding_mode = y < 0 ? 2 : 1;
        }
        if (x < 0) {
            xNegative = true;
            if (x == Long.MIN_VALUE) {
                divide(make(x), make(y), quotient, remainder, rounding_mode);
                return;
            }
            x = -x;
        } else {
            xNegative = false;
        }
        if (y < 0) {
            yNegative = true;
            if (y == Long.MIN_VALUE) {
                if (rounding_mode == 3) {
                    if (quotient != null) {
                        quotient.set(0);
                    }
                    if (remainder != null) {
                        remainder.set(x);
                        return;
                    }
                    return;
                }
                divide(make(x), make(y), quotient, remainder, rounding_mode);
                return;
            }
            y = -y;
        } else {
            yNegative = false;
        }
        long q = x / y;
        long r = x % y;
        boolean qNegative = xNegative ^ yNegative;
        boolean add_one = false;
        if (r != 0) {
            switch (rounding_mode) {
                case 1:
                case 2:
                    if (qNegative == (rounding_mode == 1)) {
                        add_one = true;
                    }
                    break;
                case 4:
                    add_one = r > ((y - (1 & q)) >> 1);
                    break;
            }
        }
        if (quotient != null) {
            if (add_one) {
                q++;
            }
            if (qNegative) {
                q = -q;
            }
            quotient.set(q);
        }
        if (remainder != null) {
            if (add_one) {
                r = y - r;
                xNegative = !xNegative;
            }
            if (xNegative) {
                r = -r;
            }
            remainder.set(r);
        }
    }

    public static void divide(IntNum x, IntNum y, IntNum quotient, IntNum remainder, int rounding_mode) {
        int xlen;
        int xlen2;
        int rlen;
        int qlen;
        IntNum tmp;
        if ((x.words == null || x.ival <= 2) && (y.words == null || y.ival <= 2)) {
            long x_l = x.longValue();
            long y_l = y.longValue();
            if (x_l != Long.MIN_VALUE && y_l != Long.MIN_VALUE) {
                divide(x_l, y_l, quotient, remainder, rounding_mode);
                return;
            }
        }
        boolean xNegative = x.isNegative();
        boolean yNegative = y.isNegative();
        boolean qNegative = xNegative ^ yNegative;
        int ylen = y.words == null ? 1 : y.ival;
        int[] ywords = new int[ylen];
        y.getAbsolute(ywords);
        while (ylen > 1 && ywords[ylen - 1] == 0) {
            ylen--;
        }
        int xlen3 = x.words == null ? 1 : x.ival;
        int[] xwords = new int[xlen3 + 2];
        x.getAbsolute(xwords);
        while (true) {
            xlen = xlen3;
            if (xlen <= 1 || xwords[xlen - 1] != 0) {
                break;
            } else {
                xlen3 = xlen - 1;
            }
        }
        int cmpval = MPN.cmp(xwords, xlen, ywords, ylen);
        if (cmpval < 0) {
            xwords = ywords;
            ywords = xwords;
            rlen = xlen;
            qlen = 1;
            xwords[0] = 0;
        } else if (cmpval == 0) {
            xwords[0] = 1;
            qlen = 1;
            ywords[0] = 0;
            rlen = 1;
        } else if (ylen == 1) {
            qlen = xlen;
            rlen = 1;
            ywords[0] = MPN.divmod_1(xwords, xwords, xlen, ywords[0]);
        } else {
            int nshift = MPN.count_leading_zeros(ywords[ylen - 1]);
            if (nshift != 0) {
                MPN.lshift(ywords, 0, ywords, ylen, nshift);
                int x_high = MPN.lshift(xwords, 0, xwords, xlen, nshift);
                xwords[xlen] = x_high;
                xlen++;
            }
            if (xlen == ylen) {
                xlen2 = xlen + 1;
                xwords[xlen] = 0;
            } else {
                xlen2 = xlen;
            }
            MPN.divide(xwords, xlen2, ywords, ylen);
            rlen = ylen;
            MPN.rshift0(ywords, xwords, 0, rlen, nshift);
            qlen = (xlen2 + 1) - ylen;
            if (quotient != null) {
                for (int i = 0; i < qlen; i++) {
                    xwords[i] = xwords[i + ylen];
                }
            }
        }
        while (rlen > 1 && ywords[rlen - 1] == 0) {
            rlen--;
        }
        if (ywords[rlen - 1] < 0) {
            ywords[rlen] = 0;
            rlen++;
        }
        boolean add_one = false;
        if (rlen > 1 || ywords[0] != 0) {
            if (rounding_mode == 5) {
                rounding_mode = yNegative ? 2 : 1;
            }
            switch (rounding_mode) {
                case 1:
                case 2:
                    if (qNegative == (rounding_mode == 1)) {
                        add_one = true;
                    }
                    break;
                case 4:
                    IntNum tmp2 = remainder == null ? new IntNum() : remainder;
                    tmp2.set(ywords, rlen);
                    IntNum tmp3 = shift(tmp2, 1);
                    if (yNegative) {
                        tmp3.setNegative();
                    }
                    int cmp = compare(tmp3, y);
                    if (yNegative) {
                        cmp = -cmp;
                    }
                    add_one = cmp == 1 || (cmp == 0 && (xwords[0] & 1) != 0);
                    break;
            }
        }
        if (quotient != null) {
            if (xwords[qlen - 1] < 0) {
                xwords[qlen] = 0;
                qlen++;
            }
            quotient.set(xwords, qlen);
            if (qNegative) {
                if (add_one) {
                    quotient.setInvert();
                } else {
                    quotient.setNegative();
                }
            } else if (add_one) {
                quotient.setAdd(1);
            }
        }
        if (remainder != null) {
            remainder.set(ywords, rlen);
            if (add_one) {
                if (y.words == null) {
                    tmp = remainder;
                    tmp.set(yNegative ? ywords[0] + y.ival : ywords[0] - y.ival);
                } else {
                    tmp = add(remainder, y, yNegative ? 1 : -1);
                }
                if (xNegative) {
                    remainder.setNegative(tmp);
                    return;
                } else {
                    remainder.set(tmp);
                    return;
                }
            }
            if (xNegative) {
                remainder.setNegative();
            }
        }
    }

    public static IntNum quotient(IntNum x, IntNum y, int rounding_mode) {
        IntNum quotient = new IntNum();
        divide(x, y, quotient, (IntNum) null, rounding_mode);
        return quotient.canonicalize();
    }

    public static IntNum quotient(IntNum x, IntNum y) {
        return quotient(x, y, 3);
    }

    @Override // gnu.math.RatNum, gnu.math.RealNum
    public IntNum toExactInt(int rounding_mode) {
        return this;
    }

    @Override // gnu.math.RatNum, gnu.math.RealNum
    public RealNum toInt(int rounding_mode) {
        return this;
    }

    public static IntNum remainder(IntNum x, IntNum y, int rounding_mode) {
        if (!y.isZero()) {
            IntNum rem = new IntNum();
            divide(x, y, (IntNum) null, rem, rounding_mode);
            return rem.canonicalize();
        }
        return x;
    }

    public static IntNum remainder(IntNum x, IntNum y) {
        return remainder(x, y, 3);
    }

    public static IntNum modulo(IntNum x, IntNum y) {
        return remainder(x, y, 1);
    }

    @Override // gnu.math.RatNum, gnu.math.Numeric
    public Numeric power(IntNum y) {
        if (!isOne()) {
            if (isMinusOne()) {
                return !y.isOdd() ? one() : this;
            }
            if (y.words == null && y.ival >= 0) {
                return power(this, y.ival);
            }
            if (isZero()) {
                return y.isNegative() ? RatNum.infinity(-1) : this;
            }
            return super.power(y);
        }
        return this;
    }

    public static IntNum power(IntNum x, int y) {
        if (y <= 0) {
            if (y == 0) {
                return one();
            }
            throw new Error("negative exponent");
        }
        if (!x.isZero()) {
            int plen = x.words == null ? 1 : x.ival;
            int blen = ((x.intLength() * y) >> 5) + (plen * 2);
            boolean negative = x.isNegative() && (y & 1) != 0;
            int[] pow2 = new int[blen];
            int[] rwords = new int[blen];
            int[] work = new int[blen];
            x.getAbsolute(pow2);
            int rlen = 1;
            rwords[0] = 1;
            while (true) {
                if ((y & 1) != 0) {
                    MPN.mul(work, pow2, plen, rwords, rlen);
                    int[] temp = work;
                    work = rwords;
                    rwords = temp;
                    rlen += plen;
                    while (rwords[rlen - 1] == 0) {
                        rlen--;
                    }
                }
                y >>= 1;
                if (y == 0) {
                    break;
                }
                MPN.mul(work, pow2, plen, pow2, plen);
                int[] temp2 = work;
                work = pow2;
                pow2 = temp2;
                plen *= 2;
                while (pow2[plen - 1] == 0) {
                    plen--;
                }
            }
            if (rwords[rlen - 1] < 0) {
                rlen++;
            }
            if (negative) {
                negate(rwords, rwords, rlen);
            }
            return make(rwords, rlen);
        }
        return x;
    }

    public static final int gcd(int a, int b) {
        if (b > a) {
            a = b;
            b = a;
        }
        while (b != 0) {
            if (b == 1) {
                return b;
            }
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a;
    }

    public static IntNum gcd(IntNum x, IntNum y) {
        int xval = x.ival;
        int yval = y.ival;
        if (x.words == null) {
            if (xval == 0) {
                return abs(y);
            }
            if (y.words == null && xval != Integer.MIN_VALUE && yval != Integer.MIN_VALUE) {
                if (xval < 0) {
                    xval = -xval;
                }
                if (yval < 0) {
                    yval = -yval;
                }
                return make(gcd(xval, yval));
            }
            xval = 1;
        }
        if (y.words == null) {
            if (yval == 0) {
                return abs(x);
            }
            yval = 1;
        }
        int len = xval > yval ? xval : yval;
        int[] xwords = new int[len];
        int[] ywords = new int[len];
        x.getAbsolute(xwords);
        y.getAbsolute(ywords);
        int len2 = MPN.gcd(xwords, ywords, len);
        IntNum result = new IntNum(0);
        if (xwords[len2 - 1] < 0) {
            xwords[len2] = 0;
            len2++;
        }
        result.ival = len2;
        result.words = xwords;
        return result.canonicalize();
    }

    public static IntNum lcm(IntNum x, IntNum y) {
        if (x.isZero() || y.isZero()) {
            return zero();
        }
        IntNum x2 = abs(x);
        IntNum y2 = abs(y);
        IntNum quotient = new IntNum();
        divide(times(x2, y2), gcd(x2, y2), quotient, (IntNum) null, 3);
        return quotient.canonicalize();
    }

    void setInvert() {
        if (this.words == null) {
            this.ival ^= -1;
            return;
        }
        int i = this.ival;
        while (true) {
            i--;
            if (i >= 0) {
                this.words[i] = this.words[i] ^ (-1);
            } else {
                return;
            }
        }
    }

    void setShiftLeft(IntNum x, int count) {
        int[] xwords;
        int xlen;
        if (x.words == null) {
            if (count < 32) {
                set(((long) x.ival) << count);
                return;
            } else {
                xwords = new int[]{x.ival};
                xlen = 1;
            }
        } else {
            xwords = x.words;
            xlen = x.ival;
        }
        int word_count = count >> 5;
        int count2 = count & 31;
        int new_len = xlen + word_count;
        if (count2 == 0) {
            realloc(new_len);
            int i = xlen;
            while (true) {
                i--;
                if (i < 0) {
                    break;
                } else {
                    this.words[i + word_count] = xwords[i];
                }
            }
        } else {
            new_len++;
            realloc(new_len);
            int shift_out = MPN.lshift(this.words, word_count, xwords, xlen, count2);
            int count3 = 32 - count2;
            this.words[new_len - 1] = (shift_out << count3) >> count3;
        }
        this.ival = new_len;
        int i2 = word_count;
        while (true) {
            i2--;
            if (i2 >= 0) {
                this.words[i2] = 0;
            } else {
                return;
            }
        }
    }

    void setShiftRight(IntNum x, int count) {
        if (x.words == null) {
            if (count < 32) {
                i = x.ival >> count;
            } else if (x.ival >= 0) {
                i = 0;
            }
            set(i);
            return;
        }
        if (count == 0) {
            set(x);
            return;
        }
        boolean neg = x.isNegative();
        int word_count = count >> 5;
        int count2 = count & 31;
        int d_len = x.ival - word_count;
        if (d_len <= 0) {
            set(neg ? -1 : 0);
            return;
        }
        if (this.words == null || this.words.length < d_len) {
            realloc(d_len);
        }
        MPN.rshift0(this.words, x.words, word_count, d_len, count2);
        this.ival = d_len;
        if (neg) {
            int[] iArr = this.words;
            int i = d_len - 1;
            iArr[i] = iArr[i] | ((-2) << (31 - count2));
        }
    }

    void setShift(IntNum x, int count) {
        if (count > 0) {
            setShiftLeft(x, count);
        } else {
            setShiftRight(x, -count);
        }
    }

    public static IntNum shift(IntNum x, int count) {
        int i = 0;
        if (x.words == null) {
            if (count <= 0) {
                if (count > -32) {
                    i = x.ival >> (-count);
                } else if (x.ival < 0) {
                    i = -1;
                }
                return make(i);
            }
            if (count < 32) {
                return make(((long) x.ival) << count);
            }
        }
        if (count != 0) {
            IntNum result = new IntNum(0);
            result.setShift(x, count);
            return result.canonicalize();
        }
        return x;
    }

    public static int shift(int x, int count) {
        if (count >= 32) {
            return 0;
        }
        if (count >= 0) {
            return x << count;
        }
        int count2 = -count;
        if (count2 >= 32) {
            return x < 0 ? -1 : 0;
        }
        return x >> count2;
    }

    public static long shift(long x, int count) {
        if (count >= 32) {
            return 0L;
        }
        if (count >= 0) {
            return x << count;
        }
        int count2 = -count;
        if (count2 >= 32) {
            return x < 0 ? -1L : 0L;
        }
        return x >> count2;
    }

    public void format(int radix, StringBuffer buffer) {
        if (radix == 10) {
            if (this.words == null) {
                buffer.append(this.ival);
                return;
            } else if (this.ival <= 2) {
                buffer.append(longValue());
                return;
            }
        }
        buffer.append(toString(radix));
    }

    public void format(int radix, StringBuilder buffer) {
        int[] work;
        int digit;
        if (this.words == null) {
            if (radix == 10) {
                buffer.append(this.ival);
                return;
            } else {
                buffer.append(Integer.toString(this.ival, radix));
                return;
            }
        }
        if (this.ival <= 2) {
            long lval = longValue();
            if (radix == 10) {
                buffer.append(lval);
                return;
            } else {
                buffer.append(Long.toString(lval, radix));
                return;
            }
        }
        boolean neg = isNegative();
        if (neg || radix != 16) {
            work = new int[this.ival];
            getAbsolute(work);
        } else {
            work = this.words;
        }
        int len = this.ival;
        if (radix == 16) {
            if (neg) {
                buffer.append('-');
            }
            int buf_start = buffer.length();
            int i = len;
            while (true) {
                i--;
                if (i >= 0) {
                    int word = work[i];
                    int j = 8;
                    while (true) {
                        j--;
                        if (j >= 0) {
                            int hex_digit = (word >> (j * 4)) & 15;
                            if (hex_digit > 0 || buffer.length() > buf_start) {
                                buffer.append(Character.forDigit(hex_digit, 16));
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        } else {
            int chars_per_word = MPN.chars_per_word(radix);
            int wradix = radix;
            int j2 = chars_per_word;
            while (true) {
                j2--;
                if (j2 <= 0) {
                    break;
                } else {
                    wradix *= radix;
                }
            }
            int i2 = buffer.length();
            do {
                int wdigit = MPN.divmod_1(work, work, len, wradix);
                while (len > 0 && work[len - 1] == 0) {
                    len--;
                }
                int j3 = chars_per_word;
                while (true) {
                    j3--;
                    if (j3 < 0 || (len == 0 && wdigit == 0)) {
                        break;
                    }
                    if (wdigit < 0) {
                        long ldigit = ((long) wdigit) & (-1);
                        digit = (int) (ldigit % ((long) radix));
                    } else {
                        digit = wdigit % radix;
                    }
                    wdigit /= radix;
                    buffer.append(Character.forDigit(digit, radix));
                }
            } while (len != 0);
            if (neg) {
                buffer.append('-');
            }
            for (int j4 = buffer.length() - 1; i2 < j4; j4--) {
                char tmp = buffer.charAt(i2);
                buffer.setCharAt(i2, buffer.charAt(j4));
                buffer.setCharAt(j4, tmp);
                i2++;
            }
        }
    }

    @Override // gnu.math.Complex, gnu.math.Quantity, gnu.math.Numeric
    public String toString(int radix) {
        if (this.words == null) {
            return Integer.toString(this.ival, radix);
        }
        if (this.ival <= 2) {
            return Long.toString(longValue(), radix);
        }
        int buf_size = this.ival * (MPN.chars_per_word(radix) + 1);
        StringBuilder buffer = new StringBuilder(buf_size);
        format(radix, buffer);
        return buffer.toString();
    }

    @Override // gnu.math.Numeric, java.lang.Number
    public int intValue() {
        return this.words == null ? this.ival : this.words[0];
    }

    public static int intValue(Object obj) {
        IntNum inum = (IntNum) obj;
        if (inum.words != null) {
            throw new ClassCastException("integer too large");
        }
        return inum.ival;
    }

    @Override // gnu.math.Complex, gnu.math.Numeric, java.lang.Number
    public long longValue() {
        if (this.words == null) {
            return this.ival;
        }
        if (this.ival == 1) {
            return this.words[0];
        }
        return (((long) this.words[1]) << 32) + (((long) this.words[0]) & 4294967295L);
    }

    public int hashCode() {
        return this.words == null ? this.ival : this.words[0] + this.words[this.ival - 1];
    }

    public static boolean equals(IntNum x, IntNum y) {
        if (x.words == null && y.words == null) {
            return x.ival == y.ival;
        }
        if (x.words == null || y.words == null || x.ival != y.ival) {
            return false;
        }
        int i = x.ival;
        do {
            i--;
            if (i < 0) {
                return true;
            }
        } while (x.words[i] == y.words[i]);
        return false;
    }

    @Override // gnu.math.RatNum, gnu.math.Complex, gnu.math.Numeric
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IntNum)) {
            return false;
        }
        return equals(this, (IntNum) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gnu.math.IntNum valueOf(char[] r7, int r8, int r9, int r10, boolean r11) {
        /*
            r0 = 0
            byte[] r2 = new byte[r9]
            r5 = 0
            r1 = r0
        L5:
            if (r5 >= r9) goto L2b
            int r6 = r8 + r5
            char r3 = r7[r6]
            r6 = 45
            if (r3 != r6) goto L15
            r11 = 1
            r0 = r1
        L11:
            int r5 = r5 + 1
            r1 = r0
            goto L5
        L15:
            r6 = 95
            if (r3 == r6) goto L36
            if (r1 != 0) goto L25
            r6 = 32
            if (r3 == r6) goto L36
            r6 = 9
            if (r3 != r6) goto L25
            r0 = r1
            goto L11
        L25:
            int r4 = java.lang.Character.digit(r3, r10)
            if (r4 >= 0) goto L30
        L2b:
            gnu.math.IntNum r6 = valueOf(r2, r1, r11, r10)
            return r6
        L30:
            int r0 = r1 + 1
            byte r6 = (byte) r4
            r2[r1] = r6
            goto L11
        L36:
            r0 = r1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.math.IntNum.valueOf(char[], int, int, int, boolean):gnu.math.IntNum");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gnu.math.IntNum valueOf(java.lang.String r12, int r13) throws java.lang.NumberFormatException {
        /*
            r11 = 43
            r10 = 1
            int r6 = r12.length()
            int r8 = r6 + r13
            r9 = 28
            if (r8 > r9) goto L2d
            if (r6 <= r10) goto L24
            r8 = 0
            char r8 = r12.charAt(r8)
            if (r8 != r11) goto L24
            char r8 = r12.charAt(r10)
            int r8 = java.lang.Character.digit(r8, r13)
            if (r8 < 0) goto L24
            java.lang.String r12 = r12.substring(r10)
        L24:
            long r8 = java.lang.Long.parseLong(r12, r13)
            gnu.math.IntNum r8 = make(r8)
        L2c:
            return r8
        L2d:
            r0 = 0
            byte[] r2 = new byte[r6]
            r7 = 0
            r5 = 0
            r1 = r0
        L33:
            if (r5 >= r6) goto L87
            char r3 = r12.charAt(r5)
            r8 = 45
            if (r3 != r8) goto L45
            if (r5 != 0) goto L45
            r7 = 1
            r0 = r1
        L41:
            int r5 = r5 + 1
            r1 = r0
            goto L33
        L45:
            if (r3 != r11) goto L4b
            if (r5 != 0) goto L4b
            r0 = r1
            goto L41
        L4b:
            r8 = 95
            if (r3 == r8) goto L8c
            if (r1 != 0) goto L5b
            r8 = 32
            if (r3 == r8) goto L8c
            r8 = 9
            if (r3 != r8) goto L5b
            r0 = r1
            goto L41
        L5b:
            int r4 = java.lang.Character.digit(r3, r13)
            if (r4 >= 0) goto L81
            java.lang.NumberFormatException r8 = new java.lang.NumberFormatException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "For input string: \""
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r9 = r9.append(r12)
            r10 = 34
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L81:
            int r0 = r1 + 1
            byte r8 = (byte) r4
            r2[r1] = r8
            goto L41
        L87:
            gnu.math.IntNum r8 = valueOf(r2, r1, r7, r13)
            goto L2c
        L8c:
            r0 = r1
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.math.IntNum.valueOf(java.lang.String, int):gnu.math.IntNum");
    }

    public static IntNum valueOf(byte[] digits, int byte_len, boolean negative, int radix) {
        int chars_per_word = MPN.chars_per_word(radix);
        int[] words = new int[(byte_len / chars_per_word) + 1];
        int size = MPN.set_str(words, digits, byte_len, radix);
        if (size == 0) {
            return zero();
        }
        if (words[size - 1] < 0) {
            words[size] = 0;
            size++;
        }
        if (negative) {
            negate(words, words, size);
        }
        return make(words, size);
    }

    public static IntNum valueOf(String s) throws NumberFormatException {
        return valueOf(s, 10);
    }

    @Override // gnu.math.Complex, gnu.math.Quantity, java.lang.Number
    public double doubleValue() {
        if (this.words == null) {
            return this.ival;
        }
        if (this.ival <= 2) {
            return longValue();
        }
        if (isNegative()) {
            return neg(this).roundToDouble(0, true, false);
        }
        return roundToDouble(0, false, false);
    }

    boolean checkBits(int n) {
        if (n <= 0) {
            return false;
        }
        if (this.words == null) {
            return n > 31 || (this.ival & ((1 << n) + (-1))) != 0;
        }
        int i = 0;
        while (i < (n >> 5)) {
            if (this.words[i] != 0) {
                return true;
            }
            i++;
        }
        return ((n & 31) == 0 || (this.words[i] & ((1 << (n & 31)) + (-1))) == 0) ? false : true;
    }

    public double roundToDouble(int exp, boolean neg, boolean remainder) {
        long m;
        int il = intLength();
        int exp2 = exp + (il - 1);
        if (exp2 < -1075) {
            return neg ? -0.0d : 0.0d;
        }
        if (exp2 > 1023) {
            return neg ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
        }
        int ml = exp2 >= -1022 ? 53 : exp2 + 53 + 1022;
        int excess_bits = il - (ml + 1);
        if (excess_bits > 0) {
            m = this.words == null ? this.ival >> excess_bits : MPN.rshift_long(this.words, this.ival, excess_bits);
        } else {
            m = longValue() << (-excess_bits);
        }
        if (exp2 == 1023 && (m >> 1) == 9007199254740991L) {
            return (remainder || checkBits(il - ml)) ? neg ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY : neg ? -1.7976931348623157E308d : Double.MAX_VALUE;
        }
        if ((1 & m) == 1 && ((2 & m) == 2 || remainder || checkBits(excess_bits))) {
            m += 2;
            if ((18014398509481984L & m) != 0) {
                exp2++;
                m >>= 1;
            } else if (ml == 52 && (9007199254740992L & m) != 0) {
                exp2++;
            }
        }
        long m2 = m >> 1;
        long bits_sign = neg ? Long.MIN_VALUE : 0L;
        int exp3 = exp2 + 1023;
        long bits_exp = exp3 <= 0 ? 0L : ((long) exp3) << 52;
        long bits_mant = m2 & (-4503599627370497L);
        return Double.longBitsToDouble(bits_sign | bits_exp | bits_mant);
    }

    @Override // gnu.math.RealNum, gnu.math.Complex, gnu.math.Quantity, gnu.math.Numeric
    public Numeric add(Object y, int k) {
        if (y instanceof IntNum) {
            return add(this, (IntNum) y, k);
        }
        if (!(y instanceof Numeric)) {
            throw new IllegalArgumentException();
        }
        return ((Numeric) y).addReversed(this, k);
    }

    @Override // gnu.math.RealNum, gnu.math.Complex, gnu.math.Quantity, gnu.math.Numeric
    public Numeric mul(Object y) {
        if (y instanceof IntNum) {
            return times(this, (IntNum) y);
        }
        if (!(y instanceof Numeric)) {
            throw new IllegalArgumentException();
        }
        return ((Numeric) y).mulReversed(this);
    }

    @Override // gnu.math.RealNum, gnu.math.Complex, gnu.math.Quantity, gnu.math.Numeric
    public Numeric div(Object y) {
        if (y instanceof RatNum) {
            RatNum r = (RatNum) y;
            return RatNum.make(times(this, r.denominator()), r.numerator());
        }
        if (!(y instanceof Numeric)) {
            throw new IllegalArgumentException();
        }
        return ((Numeric) y).divReversed(this);
    }

    public void getAbsolute(int[] words) {
        int len;
        if (this.words == null) {
            len = 1;
            words[0] = this.ival;
        } else {
            len = this.ival;
            int i = len;
            while (true) {
                i--;
                if (i < 0) {
                    break;
                } else {
                    words[i] = this.words[i];
                }
            }
        }
        if (words[len - 1] < 0) {
            negate(words, words, len);
        }
        int i2 = words.length;
        while (true) {
            i2--;
            if (i2 > len) {
                words[i2] = 0;
            } else {
                return;
            }
        }
    }

    public static boolean negate(int[] dest, int[] src, int len) {
        long carry = 1;
        boolean negative = src[len + (-1)] < 0;
        for (int i = 0; i < len; i++) {
            long carry2 = carry + (((long) (src[i] ^ (-1))) & 4294967295L);
            dest[i] = (int) carry2;
            carry = carry2 >> 32;
        }
        return negative && dest[len + (-1)] < 0;
    }

    public void setNegative(IntNum x) {
        int len = x.ival;
        if (x.words == null) {
            if (len == Integer.MIN_VALUE) {
                set(-len);
                return;
            } else {
                set(-len);
                return;
            }
        }
        realloc(len + 1);
        if (negate(this.words, x.words, len)) {
            this.words[len] = 0;
            len++;
        }
        this.ival = len;
    }

    public final void setNegative() {
        setNegative(this);
    }

    public static IntNum abs(IntNum x) {
        return x.isNegative() ? neg(x) : x;
    }

    public static IntNum neg(IntNum x) {
        if (x.words == null && x.ival != Integer.MIN_VALUE) {
            return make(-x.ival);
        }
        IntNum result = new IntNum(0);
        result.setNegative(x);
        return result.canonicalize();
    }

    @Override // gnu.math.Complex, gnu.math.Quantity, gnu.math.Numeric
    public Numeric neg() {
        return neg(this);
    }

    public int intLength() {
        return this.words == null ? MPN.intLength(this.ival) : MPN.intLength(this.words, this.ival);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput out) throws IOException {
        int i = 0;
        int nwords = this.words == null ? 1 : wordsNeeded(this.words, this.ival);
        if (nwords <= 1) {
            if (this.words == null) {
                i = this.ival;
            } else if (this.words.length != 0) {
                i = this.words[0];
            }
            if (i >= -1073741824) {
                out.writeInt(i);
                return;
            } else {
                out.writeInt(-2147483647);
                out.writeInt(i);
                return;
            }
        }
        out.writeInt(Integer.MIN_VALUE | nwords);
        while (true) {
            nwords--;
            if (nwords >= 0) {
                out.writeInt(this.words[nwords]);
            } else {
                return;
            }
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        int i = in.readInt();
        if (i <= -1073741824) {
            i &= ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
            if (i == 1) {
                i = in.readInt();
            } else {
                int[] w = new int[i];
                int j = i;
                while (true) {
                    j--;
                    if (j < 0) {
                        break;
                    } else {
                        w[j] = in.readInt();
                    }
                }
                this.words = w;
            }
        }
        this.ival = i;
    }

    public Object readResolve() throws ObjectStreamException {
        return canonicalize();
    }

    public BigInteger asBigInteger() {
        return (this.words == null || this.ival <= 2) ? BigInteger.valueOf(longValue()) : new BigInteger(toString());
    }

    @Override // gnu.math.RealNum
    public BigDecimal asBigDecimal() {
        if (this.words == null) {
            return new BigDecimal(this.ival);
        }
        if (this.ival <= 2) {
            return BigDecimal.valueOf(longValue());
        }
        return new BigDecimal(toString());
    }

    public boolean inRange(long lo, long hi) {
        return compare(this, lo) >= 0 && compare(this, hi) <= 0;
    }

    public boolean inIntRange() {
        return inRange(-2147483648L, 2147483647L);
    }

    public boolean inLongRange() {
        return inRange(Long.MIN_VALUE, Long.MAX_VALUE);
    }
}

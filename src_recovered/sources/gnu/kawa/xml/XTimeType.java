package gnu.kawa.xml;

import android.support.v4.media.TransportMediator;
import gnu.bytecode.ClassType;
import gnu.math.DateTime;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class XTimeType extends XDataType {
    private static TimeZone fixedTimeZone;
    static ClassType typeDateTime = ClassType.make("gnu.math.DateTime");
    public static final XTimeType dateTimeType = new XTimeType("dateTime", 20);
    public static final XTimeType dateType = new XTimeType("date", 21);
    public static final XTimeType timeType = new XTimeType("time", 22);
    public static final XTimeType gYearMonthType = new XTimeType("gYearMonth", 23);
    public static final XTimeType gYearType = new XTimeType("gYear", 24);
    public static final XTimeType gMonthType = new XTimeType("gMonth", 27);
    public static final XTimeType gMonthDayType = new XTimeType("gMonthDay", 25);
    public static final XTimeType gDayType = new XTimeType("gDay", 26);

    XTimeType(String name, int code) {
        super(name, typeDateTime, code);
    }

    static int components(int typeCode) {
        switch (typeCode) {
            case 20:
            case 28:
                return TransportMediator.KEYCODE_MEDIA_PLAY;
            case 21:
                return 14;
            case 22:
                return 112;
            case 23:
                return 6;
            case 24:
                return 2;
            case 25:
                return 12;
            case 26:
                return 8;
            case 27:
                return 4;
            case 29:
                return 6;
            case 30:
                return 120;
            default:
                return 0;
        }
    }

    public DateTime now() {
        return new DateTime(components(this.typeCode) | 128, (GregorianCalendar) Calendar.getInstance(fixedTimeZone()));
    }

    private static synchronized TimeZone fixedTimeZone() {
        if (fixedTimeZone == null) {
            int offset = TimeZone.getDefault().getRawOffset() / 60000;
            fixedTimeZone = DateTime.minutesToTimeZone(offset);
        }
        return fixedTimeZone;
    }

    public static DateTime parseDateTime(String value, int mask) {
        DateTime time = DateTime.parse(value, mask);
        if (time.isZoneUnspecified()) {
            time.setTimeZone(fixedTimeZone());
        }
        return time;
    }

    @Override // gnu.kawa.xml.XDataType
    public Object valueOf(String value) {
        return parseDateTime(value, components(this.typeCode));
    }

    @Override // gnu.kawa.xml.XDataType, gnu.bytecode.Type
    public boolean isInstance(Object obj) {
        if (!(obj instanceof DateTime)) {
            return false;
        }
        int thisMask = components(this.typeCode);
        int objMask = ((DateTime) obj).components();
        return thisMask == objMask;
    }
}

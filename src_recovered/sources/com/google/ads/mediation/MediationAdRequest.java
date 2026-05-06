package com.google.ads.mediation;

import android.location.Location;
import com.google.ads.AdRequest;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MediationAdRequest {
    private final Date zzcQ;
    private final AdRequest.Gender zzcR;
    private final Set<String> zzcS;
    private final boolean zzcT;
    private final Location zzcU;

    public MediationAdRequest(Date date, AdRequest.Gender gender, Set<String> set, boolean z, Location location) {
        this.zzcQ = date;
        this.zzcR = gender;
        this.zzcS = set;
        this.zzcT = z;
        this.zzcU = location;
    }

    public Integer getAgeInYears() {
        if (this.zzcQ == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(this.zzcQ);
        Integer numValueOf = Integer.valueOf(calendar2.get(1) - calendar.get(1));
        return (calendar2.get(2) < calendar.get(2) || (calendar2.get(2) == calendar.get(2) && calendar2.get(5) < calendar.get(5))) ? Integer.valueOf(numValueOf.intValue() - 1) : numValueOf;
    }

    public Date getBirthday() {
        return this.zzcQ;
    }

    public AdRequest.Gender getGender() {
        return this.zzcR;
    }

    public Set<String> getKeywords() {
        return this.zzcS;
    }

    public Location getLocation() {
        return this.zzcU;
    }

    public boolean isTesting() {
        return this.zzcT;
    }
}

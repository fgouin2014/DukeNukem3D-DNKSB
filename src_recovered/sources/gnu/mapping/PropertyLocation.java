package gnu.mapping;

import gnu.lists.LList;
import gnu.lists.Pair;

/* JADX INFO: loaded from: classes.dex */
public class PropertyLocation extends Location {
    Pair pair;

    @Override // gnu.mapping.Location
    public final Object get(Object defaultValue) {
        return this.pair.getCar();
    }

    @Override // gnu.mapping.Location
    public boolean isBound() {
        return true;
    }

    @Override // gnu.mapping.Location
    public final void set(Object newValue) {
        this.pair.setCar(newValue);
    }

    public static Object getPropertyList(Object symbol, Environment env) {
        return env.get(Symbol.PLIST, symbol, LList.Empty);
    }

    public static Object getPropertyList(Object symbol) {
        return Environment.getCurrent().get(Symbol.PLIST, symbol, LList.Empty);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0068 A[Catch: all -> 0x0071, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0016, B:9:0x001b, B:18:0x0041, B:20:0x004f, B:22:0x0057, B:23:0x005b, B:24:0x0068, B:14:0x0024, B:16:0x0033, B:17:0x0036, B:11:0x001f, B:12:0x0022), top: B:28:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setPropertyList(java.lang.Object r11, java.lang.Object r12, gnu.mapping.Environment r13) {
        /*
            monitor-enter(r13)
            gnu.mapping.Symbol r10 = gnu.mapping.Symbol.PLIST     // Catch: java.lang.Throwable -> L71
            gnu.mapping.Location r1 = r13.lookup(r10, r11)     // Catch: java.lang.Throwable -> L71
            boolean r10 = r11 instanceof gnu.mapping.Symbol     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L1f
            r0 = r11
            gnu.mapping.Symbol r0 = (gnu.mapping.Symbol) r0     // Catch: java.lang.Throwable -> L71
            r8 = r0
            gnu.lists.LList r10 = gnu.lists.LList.Empty     // Catch: java.lang.Throwable -> L71
            java.lang.Object r3 = r1.get(r10)     // Catch: java.lang.Throwable -> L71
            r4 = r3
        L16:
            boolean r10 = r4 instanceof gnu.lists.Pair     // Catch: java.lang.Throwable -> L71
            if (r10 != 0) goto L24
            r4 = r12
        L1b:
            boolean r10 = r4 instanceof gnu.lists.Pair     // Catch: java.lang.Throwable -> L71
            if (r10 != 0) goto L41
        L1f:
            r1.set(r12)     // Catch: java.lang.Throwable -> L71
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L71
            return
        L24:
            r0 = r4
            gnu.lists.Pair r0 = (gnu.lists.Pair) r0     // Catch: java.lang.Throwable -> L71
            r5 = r0
            java.lang.Object r7 = r5.getCar()     // Catch: java.lang.Throwable -> L71
            r10 = 0
            java.lang.Object r10 = plistGet(r12, r7, r10)     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L36
            r13.remove(r8, r7)     // Catch: java.lang.Throwable -> L71
        L36:
            java.lang.Object r10 = r5.getCdr()     // Catch: java.lang.Throwable -> L71
            gnu.lists.Pair r10 = (gnu.lists.Pair) r10     // Catch: java.lang.Throwable -> L71
            java.lang.Object r4 = r10.getCdr()     // Catch: java.lang.Throwable -> L71
            goto L16
        L41:
            r0 = r4
            gnu.lists.Pair r0 = (gnu.lists.Pair) r0     // Catch: java.lang.Throwable -> L71
            r5 = r0
            java.lang.Object r7 = r5.getCar()     // Catch: java.lang.Throwable -> L71
            gnu.mapping.Location r2 = r13.lookup(r8, r7)     // Catch: java.lang.Throwable -> L71
            if (r2 == 0) goto L68
            gnu.mapping.Location r2 = r2.getBase()     // Catch: java.lang.Throwable -> L71
            boolean r10 = r2 instanceof gnu.mapping.PropertyLocation     // Catch: java.lang.Throwable -> L71
            if (r10 == 0) goto L68
            r0 = r2
            gnu.mapping.PropertyLocation r0 = (gnu.mapping.PropertyLocation) r0     // Catch: java.lang.Throwable -> L71
            r6 = r0
        L5b:
            java.lang.Object r9 = r5.getCdr()     // Catch: java.lang.Throwable -> L71
            gnu.lists.Pair r9 = (gnu.lists.Pair) r9     // Catch: java.lang.Throwable -> L71
            r6.pair = r9     // Catch: java.lang.Throwable -> L71
            java.lang.Object r4 = r9.getCdr()     // Catch: java.lang.Throwable -> L71
            goto L1b
        L68:
            gnu.mapping.PropertyLocation r6 = new gnu.mapping.PropertyLocation     // Catch: java.lang.Throwable -> L71
            r6.<init>()     // Catch: java.lang.Throwable -> L71
            r13.addLocation(r8, r7, r6)     // Catch: java.lang.Throwable -> L71
            goto L5b
        L71:
            r10 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L71
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.mapping.PropertyLocation.setPropertyList(java.lang.Object, java.lang.Object, gnu.mapping.Environment):void");
    }

    public static void setPropertyList(Object symbol, Object plist) {
        setPropertyList(symbol, plist, Environment.getCurrent());
    }

    public static Object getProperty(Object symbol, Object property, Object defaultValue, Environment env) {
        if (!(symbol instanceof Symbol)) {
            if (symbol instanceof String) {
                symbol = Namespace.getDefaultSymbol((String) symbol);
            } else {
                return plistGet(env.get(Symbol.PLIST, symbol, LList.Empty), property, defaultValue);
            }
        }
        return env.get((Symbol) symbol, property, defaultValue);
    }

    public static Object getProperty(Object symbol, Object property, Object defaultValue) {
        return getProperty(symbol, property, defaultValue, Environment.getCurrent());
    }

    public static void putProperty(Object symbol, Object property, Object newValue, Environment env) {
        if (!(symbol instanceof Symbol)) {
            if (symbol instanceof String) {
                symbol = Namespace.getDefaultSymbol((String) symbol);
            } else {
                Location lloc = env.getLocation(Symbol.PLIST, symbol);
                lloc.set(plistPut(lloc.get(LList.Empty), property, newValue));
                return;
            }
        }
        Location loc = env.lookup((Symbol) symbol, property);
        if (loc != null) {
            Location loc2 = loc.getBase();
            if (loc2 instanceof PropertyLocation) {
                ((PropertyLocation) loc2).set(newValue);
                return;
            }
        }
        Location lloc2 = env.getLocation(Symbol.PLIST, symbol);
        Object plist = lloc2.get(LList.Empty);
        Pair pair = new Pair(newValue, plist);
        Object plist2 = new Pair(property, pair);
        lloc2.set(plist2);
        PropertyLocation ploc = new PropertyLocation();
        ploc.pair = pair;
        env.addLocation((Symbol) symbol, property, ploc);
    }

    public static void putProperty(Object symbol, Object property, Object newValue) {
        putProperty(symbol, property, newValue, Environment.getCurrent());
    }

    public static boolean removeProperty(Object symbol, Object property, Environment env) {
        Location ploc = env.lookup(Symbol.PLIST, symbol);
        if (ploc == null) {
            return false;
        }
        Object plist = ploc.get(LList.Empty);
        if (!(plist instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) plist;
        Pair prev = null;
        while (pair.getCar() != property) {
            Object next = pair.getCdr();
            if (!(next instanceof Pair)) {
                return false;
            }
            prev = pair;
            pair = (Pair) next;
        }
        Object tail = ((Pair) pair.getCdr()).getCdr();
        if (prev == null) {
            ploc.set(tail);
        } else {
            prev.setCdr(tail);
        }
        if (symbol instanceof Symbol) {
            env.remove((Symbol) symbol, property);
        }
        return true;
    }

    public static boolean removeProperty(Object symbol, Object property) {
        return removeProperty(symbol, property, Environment.getCurrent());
    }

    public static Object plistGet(Object plist, Object prop, Object dfault) {
        while (plist instanceof Pair) {
            Pair pair = (Pair) plist;
            if (pair.getCar() == prop) {
                Object dfault2 = ((Pair) pair.getCdr()).getCar();
                return dfault2;
            }
        }
        return dfault;
    }

    public static Object plistPut(Object plist, Object prop, Object value) {
        Object p = plist;
        while (p instanceof Pair) {
            Pair pair = (Pair) p;
            Pair next = (Pair) pair.getCdr();
            if (pair.getCar() == prop) {
                next.setCar(value);
                return plist;
            }
            p = next.getCdr();
        }
        return new Pair(prop, new Pair(value, plist));
    }

    public static Object plistRemove(Object plist, Object prop) {
        Pair prev = null;
        Object p = plist;
        while (p instanceof Pair) {
            Pair pair = (Pair) p;
            Pair next = (Pair) pair.getCdr();
            p = next.getCdr();
            if (pair.getCar() == prop) {
                if (prev == null) {
                    return p;
                }
                prev.setCdr(p);
                return plist;
            }
            prev = next;
        }
        return plist;
    }
}

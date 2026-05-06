package gnu.mapping;

/* JADX INFO: loaded from: classes.dex */
public class InheritingEnvironment extends SimpleEnvironment {
    int baseTimestamp;
    Environment[] inherited;
    Namespace[] namespaceMap;
    int numInherited;
    Object[] propertyMap;

    public InheritingEnvironment(String name, Environment parent) {
        super(name);
        addParent(parent);
        if (parent instanceof SimpleEnvironment) {
            SimpleEnvironment simpleEnvironment = (SimpleEnvironment) parent;
            int timestamp = simpleEnvironment.currentTimestamp + 1;
            simpleEnvironment.currentTimestamp = timestamp;
            this.baseTimestamp = timestamp;
            this.currentTimestamp = timestamp;
        }
    }

    public final int getNumParents() {
        return this.numInherited;
    }

    public final Environment getParent(int index) {
        return this.inherited[index];
    }

    public void addParent(Environment env) {
        if (this.numInherited == 0) {
            this.inherited = new Environment[4];
        } else if (this.numInherited <= this.inherited.length) {
            Environment[] newInherited = new Environment[this.numInherited * 2];
            System.arraycopy(this.inherited, 0, newInherited, 0, this.numInherited);
            this.inherited = newInherited;
        }
        this.inherited[this.numInherited] = env;
        this.numInherited++;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[PHI: r7
  0x0035: PHI (r7v1 'sym' gnu.mapping.Symbol) = 
  (r7v0 'sym' gnu.mapping.Symbol)
  (r7v0 'sym' gnu.mapping.Symbol)
  (r7v2 'sym' gnu.mapping.Symbol)
  (r7v0 'sym' gnu.mapping.Symbol)
 binds: [B:6:0x0009, B:8:0x0010, B:15:0x002d, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055 A[PHI: r4
  0x0055: PHI (r4v1 'prop' java.lang.Object) = 
  (r4v0 'prop' java.lang.Object)
  (r4v0 'prop' java.lang.Object)
  (r4v2 'prop' java.lang.Object)
  (r4v0 'prop' java.lang.Object)
 binds: [B:17:0x0037, B:19:0x003e, B:24:0x0054, B:22:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x002a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gnu.mapping.NamedLocation lookupInherited(gnu.mapping.Symbol r11, java.lang.Object r12, int r13) {
        /*
            r10 = this;
            r2 = 0
        L1:
            int r8 = r10.numInherited
            if (r2 >= r8) goto L73
            r7 = r11
            r4 = r12
            gnu.mapping.Namespace[] r8 = r10.namespaceMap
            if (r8 == 0) goto L35
            gnu.mapping.Namespace[] r8 = r10.namespaceMap
            int r8 = r8.length
            int r9 = r2 * 2
            if (r8 <= r9) goto L35
            gnu.mapping.Namespace[] r8 = r10.namespaceMap
            int r9 = r2 * 2
            r5 = r8[r9]
            gnu.mapping.Namespace[] r8 = r10.namespaceMap
            int r9 = r2 * 2
            int r9 = r9 + 1
            r0 = r8[r9]
            if (r5 != 0) goto L24
            if (r0 == 0) goto L35
        L24:
            gnu.mapping.Namespace r8 = r11.getNamespace()
            if (r8 == r0) goto L2d
        L2a:
            int r2 = r2 + 1
            goto L1
        L2d:
            java.lang.String r8 = r11.getName()
            gnu.mapping.Symbol r7 = gnu.mapping.Symbol.make(r5, r8)
        L35:
            java.lang.Object[] r8 = r10.propertyMap
            if (r8 == 0) goto L55
            java.lang.Object[] r8 = r10.propertyMap
            int r8 = r8.length
            int r9 = r2 * 2
            if (r8 <= r9) goto L55
            java.lang.Object[] r8 = r10.propertyMap
            int r9 = r2 * 2
            r6 = r8[r9]
            java.lang.Object[] r8 = r10.propertyMap
            int r9 = r2 * 2
            int r9 = r9 + 1
            r1 = r8[r9]
            if (r6 != 0) goto L52
            if (r1 == 0) goto L55
        L52:
            if (r12 != r1) goto L2a
            r4 = r6
        L55:
            gnu.mapping.Environment[] r8 = r10.inherited
            r8 = r8[r2]
            gnu.mapping.NamedLocation r3 = r8.lookup(r7, r4, r13)
            if (r3 == 0) goto L2a
            boolean r8 = r3.isBound()
            if (r8 == 0) goto L2a
            boolean r8 = r3 instanceof gnu.mapping.SharedLocation
            if (r8 == 0) goto L72
            r8 = r3
            gnu.mapping.SharedLocation r8 = (gnu.mapping.SharedLocation) r8
            int r8 = r8.timestamp
            int r9 = r10.baseTimestamp
            if (r8 >= r9) goto L2a
        L72:
            return r3
        L73:
            r3 = 0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.mapping.InheritingEnvironment.lookupInherited(gnu.mapping.Symbol, java.lang.Object, int):gnu.mapping.NamedLocation");
    }

    @Override // gnu.mapping.SimpleEnvironment, gnu.mapping.Environment
    public NamedLocation lookup(Symbol name, Object property, int hash) {
        NamedLocation loc = super.lookup(name, property, hash);
        return (loc == null || !loc.isBound()) ? lookupInherited(name, property, hash) : loc;
    }

    @Override // gnu.mapping.SimpleEnvironment, gnu.mapping.Environment
    public synchronized NamedLocation getLocation(Symbol name, Object property, int hash, boolean create) {
        NamedLocation loc;
        NamedLocation xloc;
        synchronized (this) {
            NamedLocation loc2 = lookupDirect(name, property, hash);
            if (loc2 == null || !(create || loc2.isBound())) {
                if ((this.flags & 32) != 0 && create) {
                    loc = this.inherited[0].getLocation(name, property, hash, true);
                } else {
                    loc = lookupInherited(name, property, hash);
                }
                if (loc != null) {
                    if (create) {
                        xloc = addUnboundLocation(name, property, hash);
                        if ((this.flags & 1) == 0 && loc.isBound()) {
                            redefineError(name, property, xloc);
                        }
                        xloc.base = loc;
                        if (loc.value == IndirectableLocation.INDIRECT_FLUIDS) {
                            xloc.value = loc.value;
                        } else if ((this.flags & 16) != 0) {
                            xloc.value = IndirectableLocation.DIRECT_ON_SET;
                        } else {
                            xloc.value = null;
                        }
                        if (xloc instanceof SharedLocation) {
                            ((SharedLocation) xloc).timestamp = this.baseTimestamp;
                        }
                    } else {
                        xloc = loc;
                    }
                } else {
                    xloc = create ? addUnboundLocation(name, property, hash) : null;
                }
            } else {
                xloc = loc2;
            }
        }
        return xloc;
    }

    @Override // gnu.mapping.SimpleEnvironment, gnu.mapping.Environment
    public LocationEnumeration enumerateAllLocations() {
        LocationEnumeration it = new LocationEnumeration(this.table, 1 << this.log2Size);
        it.env = this;
        if (this.inherited != null && this.inherited.length > 0) {
            it.inherited = this.inherited[0].enumerateAllLocations();
            it.index = 0;
        }
        return it;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        r6.prevLoc = null;
        r6.nextLoc = r6.inherited.nextLoc;
        r2 = r6.index + 1;
        r6.index = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r2 != r5.numInherited) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r6.inherited = null;
        r6.bindings = r5.table;
        r6.index = 1 << r5.log2Size;
     */
    @Override // gnu.mapping.SimpleEnvironment, gnu.mapping.Environment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean hasMoreElements(gnu.mapping.LocationEnumeration r6) {
        /*
            r5 = this;
            r4 = 0
            r1 = 1
            gnu.mapping.LocationEnumeration r2 = r6.inherited
            if (r2 == 0) goto L31
        L6:
            gnu.mapping.NamedLocation r0 = r6.nextLoc
        L8:
            gnu.mapping.LocationEnumeration r2 = r6.inherited
            r2.nextLoc = r0
            gnu.mapping.LocationEnumeration r2 = r6.inherited
            boolean r2 = r2.hasMoreElements()
            if (r2 != 0) goto L36
            r6.prevLoc = r4
            gnu.mapping.LocationEnumeration r2 = r6.inherited
            gnu.mapping.NamedLocation r2 = r2.nextLoc
            r6.nextLoc = r2
            int r2 = r6.index
            int r2 = r2 + 1
            r6.index = r2
            int r3 = r5.numInherited
            if (r2 != r3) goto L4a
            r6.inherited = r4
            gnu.mapping.NamedLocation[] r2 = r5.table
            r6.bindings = r2
            int r2 = r5.log2Size
            int r1 = r1 << r2
            r6.index = r1
        L31:
            boolean r1 = super.hasMoreElements(r6)
        L35:
            return r1
        L36:
            gnu.mapping.LocationEnumeration r2 = r6.inherited
            gnu.mapping.NamedLocation r0 = r2.nextLoc
            gnu.mapping.Symbol r2 = r0.name
            java.lang.Object r3 = r0.property
            gnu.mapping.Location r2 = r5.lookup(r2, r3)
            if (r2 != r0) goto L47
            r6.nextLoc = r0
            goto L35
        L47:
            gnu.mapping.NamedLocation r0 = r0.next
            goto L8
        L4a:
            gnu.mapping.Environment[] r2 = r5.inherited
            int r3 = r6.index
            r2 = r2[r3]
            gnu.mapping.LocationEnumeration r2 = r2.enumerateAllLocations()
            r6.inherited = r2
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.mapping.InheritingEnvironment.hasMoreElements(gnu.mapping.LocationEnumeration):boolean");
    }

    @Override // gnu.mapping.SimpleEnvironment
    protected void toStringBase(StringBuffer sbuf) {
        sbuf.append(" baseTs:");
        sbuf.append(this.baseTimestamp);
        for (int i = 0; i < this.numInherited; i++) {
            sbuf.append(" base:");
            sbuf.append(this.inherited[i].toStringVerbose());
        }
    }
}

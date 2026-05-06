package android.support.v7.widget;

import android.support.v4.util.Pools;
import android.support.v7.widget.OpReorderer;
import android.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class AdapterHelper implements OpReorderer.Callback {
    private static final boolean DEBUG = false;
    static final int POSITION_TYPE_INVISIBLE = 0;
    static final int POSITION_TYPE_NEW_OR_LAID_OUT = 1;
    private static final String TAG = "AHT";
    final Callback mCallback;
    final boolean mDisableRecycler;
    Runnable mOnItemProcessedCallback;
    final OpReorderer mOpReorderer;
    final ArrayList<UpdateOp> mPendingUpdates;
    final ArrayList<UpdateOp> mPostponedList;
    private Pools.Pool<UpdateOp> mUpdateOpPool;

    interface Callback {
        RecyclerView.ViewHolder findViewHolder(int i);

        void markViewHoldersUpdated(int i, int i2);

        void offsetPositionsForAdd(int i, int i2);

        void offsetPositionsForMove(int i, int i2);

        void offsetPositionsForRemovingInvisible(int i, int i2);

        void offsetPositionsForRemovingLaidOutOrNewView(int i, int i2);

        void onDispatchFirstPass(UpdateOp updateOp);

        void onDispatchSecondPass(UpdateOp updateOp);
    }

    static class UpdateOp {
        static final int ADD = 0;
        static final int MOVE = 3;
        static final int POOL_SIZE = 30;
        static final int REMOVE = 1;
        static final int UPDATE = 2;
        int cmd;
        int itemCount;
        int positionStart;

        UpdateOp(int i, int i2, int i3) {
            this.cmd = i;
            this.positionStart = i2;
            this.itemCount = i3;
        }

        String cmdToString() {
            switch (this.cmd) {
                case 0:
                    return "add";
                case 1:
                    return "rm";
                case 2:
                    return "up";
                case 3:
                    return "mv";
                default:
                    return "??";
            }
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                UpdateOp updateOp = (UpdateOp) obj;
                if (this.cmd != updateOp.cmd) {
                    return false;
                }
                if ((this.cmd != 3 || Math.abs(this.itemCount - this.positionStart) != 1 || this.itemCount != updateOp.positionStart || this.positionStart != updateOp.itemCount) && (this.itemCount != updateOp.itemCount || this.positionStart != updateOp.positionStart)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return (((this.cmd * 31) + this.positionStart) * 31) + this.itemCount;
        }

        public String toString() {
            return "[" + cmdToString() + ",s:" + this.positionStart + "c:" + this.itemCount + "]";
        }
    }

    AdapterHelper(Callback callback) {
        this(callback, false);
    }

    AdapterHelper(Callback callback, boolean z) {
        this.mUpdateOpPool = new Pools.SimplePool(30);
        this.mPendingUpdates = new ArrayList<>();
        this.mPostponedList = new ArrayList<>();
        this.mCallback = callback;
        this.mDisableRecycler = z;
        this.mOpReorderer = new OpReorderer(this);
    }

    private void applyAdd(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyMove(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyRemove(UpdateOp updateOp) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = updateOp.positionStart;
        int i5 = updateOp.positionStart + updateOp.itemCount;
        byte b = -1;
        int i6 = updateOp.positionStart;
        int i7 = 0;
        while (i6 < i5) {
            if (this.mCallback.findViewHolder(i6) != null || canFindInPreLayout(i6)) {
                if (b == 0) {
                    dispatchAndUpdateViewHolders(obtainUpdateOp(1, i4, i7));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b == 1) {
                    postponeAndUpdateViewHolders(obtainUpdateOp(1, i4, i7));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 = i6 - i7;
                i = i5 - i7;
                i2 = 1;
            } else {
                int i8 = i6;
                i = i5;
                i2 = i7 + 1;
                i3 = i8;
            }
            i7 = i2;
            i5 = i;
            i6 = i3 + 1;
        }
        if (i7 != updateOp.itemCount) {
            recycleUpdateOp(updateOp);
            updateOp = obtainUpdateOp(1, i4, i7);
        }
        if (b == 0) {
            dispatchAndUpdateViewHolders(updateOp);
        } else {
            postponeAndUpdateViewHolders(updateOp);
        }
    }

    private void applyUpdate(UpdateOp updateOp) {
        int i;
        int i2;
        byte b;
        int i3 = updateOp.positionStart;
        int i4 = updateOp.positionStart + updateOp.itemCount;
        int i5 = updateOp.positionStart;
        byte b2 = -1;
        int i6 = 0;
        while (i5 < i4) {
            if (this.mCallback.findViewHolder(i5) != null || canFindInPreLayout(i5)) {
                if (b2 == 0) {
                    dispatchAndUpdateViewHolders(obtainUpdateOp(2, i3, i6));
                    i6 = 0;
                    i3 = i5;
                }
                i = i3;
                i2 = i6;
                b = 1;
            } else {
                if (b2 == 1) {
                    postponeAndUpdateViewHolders(obtainUpdateOp(2, i3, i6));
                    i6 = 0;
                    i3 = i5;
                }
                i = i3;
                i2 = i6;
                b = 0;
            }
            i5++;
            byte b3 = b;
            i6 = i2 + 1;
            i3 = i;
            b2 = b3;
        }
        if (i6 != updateOp.itemCount) {
            recycleUpdateOp(updateOp);
            updateOp = obtainUpdateOp(2, i3, i6);
        }
        if (b2 == 0) {
            dispatchAndUpdateViewHolders(updateOp);
        } else {
            postponeAndUpdateViewHolders(updateOp);
        }
    }

    private boolean canFindInPreLayout(int i) {
        int size = this.mPostponedList.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = this.mPostponedList.get(i2);
            if (updateOp.cmd != 3) {
                if (updateOp.cmd == 0) {
                    int i3 = updateOp.positionStart + updateOp.itemCount;
                    for (int i4 = updateOp.positionStart; i4 < i3; i4++) {
                        if (findPositionOffset(i4, i2 + 1) == i) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            } else {
                if (findPositionOffset(updateOp.itemCount, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    private void dispatchAndUpdateViewHolders(UpdateOp updateOp) {
        int i;
        boolean z;
        if (updateOp.cmd == 0 || updateOp.cmd == 3) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iUpdatePositionWithPostponed = updatePositionWithPostponed(updateOp.positionStart, updateOp.cmd);
        int i2 = updateOp.positionStart;
        switch (updateOp.cmd) {
            case 1:
                i = 0;
                break;
            case 2:
                i = 1;
                break;
            default:
                throw new IllegalArgumentException("op should be remove or update." + updateOp);
        }
        int i3 = 1;
        int i4 = iUpdatePositionWithPostponed;
        int i5 = i2;
        for (int i6 = 1; i6 < updateOp.itemCount; i6++) {
            int iUpdatePositionWithPostponed2 = updatePositionWithPostponed(updateOp.positionStart + (i * i6), updateOp.cmd);
            switch (updateOp.cmd) {
                case 1:
                    z = iUpdatePositionWithPostponed2 == i4;
                    break;
                case 2:
                    z = iUpdatePositionWithPostponed2 == i4 + 1;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                i3++;
            } else {
                UpdateOp updateOpObtainUpdateOp = obtainUpdateOp(updateOp.cmd, i4, i3);
                dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp, i5);
                recycleUpdateOp(updateOpObtainUpdateOp);
                if (updateOp.cmd == 2) {
                    i5 += i3;
                }
                i3 = 1;
                i4 = iUpdatePositionWithPostponed2;
            }
        }
        recycleUpdateOp(updateOp);
        if (i3 > 0) {
            UpdateOp updateOpObtainUpdateOp2 = obtainUpdateOp(updateOp.cmd, i4, i3);
            dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp2, i5);
            recycleUpdateOp(updateOpObtainUpdateOp2);
        }
    }

    private void postponeAndUpdateViewHolders(UpdateOp updateOp) {
        this.mPostponedList.add(updateOp);
        switch (updateOp.cmd) {
            case 0:
                this.mCallback.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
                return;
            case 1:
                this.mCallback.offsetPositionsForRemovingLaidOutOrNewView(updateOp.positionStart, updateOp.itemCount);
                return;
            case 2:
                this.mCallback.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount);
                return;
            case 3:
                this.mCallback.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
                return;
            default:
                throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int updatePositionWithPostponed(int r8, int r9) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v7.widget.AdapterHelper.updatePositionWithPostponed(int, int):int");
    }

    AdapterHelper addUpdateOp(UpdateOp... updateOpArr) {
        Collections.addAll(this.mPendingUpdates, updateOpArr);
        return this;
    }

    public int applyPendingUpdatesToPosition(int i) {
        int i2;
        int size = this.mPendingUpdates.size();
        int i3 = 0;
        int i4 = i;
        while (i3 < size) {
            UpdateOp updateOp = this.mPendingUpdates.get(i3);
            switch (updateOp.cmd) {
                case 0:
                    if (updateOp.positionStart > i4) {
                        i2 = i4;
                        i3++;
                        i4 = i2;
                    } else {
                        i2 = updateOp.itemCount + i4;
                        i3++;
                        i4 = i2;
                    }
                    break;
                case 1:
                    if (updateOp.positionStart > i4) {
                        i2 = i4;
                        i3++;
                        i4 = i2;
                    } else {
                        if (updateOp.positionStart + updateOp.itemCount > i4) {
                            return -1;
                        }
                        i2 = i4 - updateOp.itemCount;
                        i3++;
                        i4 = i2;
                    }
                    break;
                case 2:
                default:
                    i2 = i4;
                    i3++;
                    i4 = i2;
                    break;
                case 3:
                    if (updateOp.positionStart == i4) {
                        i2 = updateOp.itemCount;
                    } else {
                        if (updateOp.positionStart < i4) {
                            i4--;
                        }
                        if (updateOp.itemCount <= i4) {
                            i2 = i4 + 1;
                        } else {
                            i2 = i4;
                        }
                    }
                    i3++;
                    i4 = i2;
                    break;
            }
        }
        return i4;
    }

    void consumePostponedUpdates() {
        int size = this.mPostponedList.size();
        for (int i = 0; i < size; i++) {
            this.mCallback.onDispatchSecondPass(this.mPostponedList.get(i));
        }
        recycleUpdateOpsAndClearList(this.mPostponedList);
    }

    void consumeUpdatesInOnePass() {
        consumePostponedUpdates();
        int size = this.mPendingUpdates.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = this.mPendingUpdates.get(i);
            switch (updateOp.cmd) {
                case 0:
                    this.mCallback.onDispatchSecondPass(updateOp);
                    this.mCallback.offsetPositionsForAdd(updateOp.positionStart, updateOp.itemCount);
                    break;
                case 1:
                    this.mCallback.onDispatchSecondPass(updateOp);
                    this.mCallback.offsetPositionsForRemovingInvisible(updateOp.positionStart, updateOp.itemCount);
                    break;
                case 2:
                    this.mCallback.onDispatchSecondPass(updateOp);
                    this.mCallback.markViewHoldersUpdated(updateOp.positionStart, updateOp.itemCount);
                    break;
                case 3:
                    this.mCallback.onDispatchSecondPass(updateOp);
                    this.mCallback.offsetPositionsForMove(updateOp.positionStart, updateOp.itemCount);
                    break;
            }
            if (this.mOnItemProcessedCallback != null) {
                this.mOnItemProcessedCallback.run();
            }
        }
        recycleUpdateOpsAndClearList(this.mPendingUpdates);
    }

    void dispatchFirstPassAndUpdateViewHolders(UpdateOp updateOp, int i) {
        this.mCallback.onDispatchFirstPass(updateOp);
        switch (updateOp.cmd) {
            case 1:
                this.mCallback.offsetPositionsForRemovingInvisible(i, updateOp.itemCount);
                return;
            case 2:
                this.mCallback.markViewHoldersUpdated(i, updateOp.itemCount);
                return;
            default:
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    int findPositionOffset(int i) {
        return findPositionOffset(i, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004c A[PHI: r1
  0x004c: PHI (r1v3 int) = (r1v1 int), (r1v1 int), (r1v5 int) binds: [B:17:0x002f, B:26:0x0046, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int findPositionOffset(int r6, int r7) {
        /*
            r5 = this;
            java.util.ArrayList<android.support.v7.widget.AdapterHelper$UpdateOp> r0 = r5.mPostponedList
            int r2 = r0.size()
            r1 = r6
        L7:
            if (r7 >= r2) goto L3e
            java.util.ArrayList<android.support.v7.widget.AdapterHelper$UpdateOp> r0 = r5.mPostponedList
            java.lang.Object r0 = r0.get(r7)
            android.support.v7.widget.AdapterHelper$UpdateOp r0 = (android.support.v7.widget.AdapterHelper.UpdateOp) r0
            int r3 = r0.cmd
            r4 = 3
            if (r3 != r4) goto L2d
            int r3 = r0.positionStart
            if (r3 != r1) goto L20
            int r0 = r0.itemCount
        L1c:
            int r7 = r7 + 1
            r1 = r0
            goto L7
        L20:
            int r3 = r0.positionStart
            if (r3 >= r1) goto L26
            int r1 = r1 + (-1)
        L26:
            int r0 = r0.itemCount
            if (r0 > r1) goto L4c
            int r0 = r1 + 1
            goto L1c
        L2d:
            int r3 = r0.positionStart
            if (r3 > r1) goto L4c
            int r3 = r0.cmd
            r4 = 1
            if (r3 != r4) goto L44
            int r3 = r0.positionStart
            int r4 = r0.itemCount
            int r3 = r3 + r4
            if (r1 >= r3) goto L3f
            r1 = -1
        L3e:
            return r1
        L3f:
            int r0 = r0.itemCount
            int r0 = r1 - r0
            goto L1c
        L44:
            int r3 = r0.cmd
            if (r3 != 0) goto L4c
            int r0 = r0.itemCount
            int r0 = r0 + r1
            goto L1c
        L4c:
            r0 = r1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v7.widget.AdapterHelper.findPositionOffset(int, int):int");
    }

    boolean hasPendingUpdates() {
        return this.mPendingUpdates.size() > 0;
    }

    @Override // android.support.v7.widget.OpReorderer.Callback
    public UpdateOp obtainUpdateOp(int i, int i2, int i3) {
        UpdateOp updateOpAcquire = this.mUpdateOpPool.acquire();
        if (updateOpAcquire == null) {
            return new UpdateOp(i, i2, i3);
        }
        updateOpAcquire.cmd = i;
        updateOpAcquire.positionStart = i2;
        updateOpAcquire.itemCount = i3;
        return updateOpAcquire;
    }

    boolean onItemRangeChanged(int i, int i2) {
        this.mPendingUpdates.add(obtainUpdateOp(2, i, i2));
        return this.mPendingUpdates.size() == 1;
    }

    boolean onItemRangeInserted(int i, int i2) {
        this.mPendingUpdates.add(obtainUpdateOp(0, i, i2));
        return this.mPendingUpdates.size() == 1;
    }

    boolean onItemRangeMoved(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.mPendingUpdates.add(obtainUpdateOp(3, i, i2));
        return this.mPendingUpdates.size() == 1;
    }

    boolean onItemRangeRemoved(int i, int i2) {
        this.mPendingUpdates.add(obtainUpdateOp(1, i, i2));
        return this.mPendingUpdates.size() == 1;
    }

    void preProcess() {
        this.mOpReorderer.reorderOps(this.mPendingUpdates);
        int size = this.mPendingUpdates.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = this.mPendingUpdates.get(i);
            switch (updateOp.cmd) {
                case 0:
                    applyAdd(updateOp);
                    break;
                case 1:
                    applyRemove(updateOp);
                    break;
                case 2:
                    applyUpdate(updateOp);
                    break;
                case 3:
                    applyMove(updateOp);
                    break;
            }
            if (this.mOnItemProcessedCallback != null) {
                this.mOnItemProcessedCallback.run();
            }
        }
        this.mPendingUpdates.clear();
    }

    @Override // android.support.v7.widget.OpReorderer.Callback
    public void recycleUpdateOp(UpdateOp updateOp) {
        if (this.mDisableRecycler) {
            return;
        }
        this.mUpdateOpPool.release(updateOp);
    }

    void recycleUpdateOpsAndClearList(List<UpdateOp> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            recycleUpdateOp(list.get(i));
        }
        list.clear();
    }

    void reset() {
        recycleUpdateOpsAndClearList(this.mPendingUpdates);
        recycleUpdateOpsAndClearList(this.mPostponedList);
    }
}

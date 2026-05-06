package com.nhaarman.listviewanimations.itemmanipulation;

import android.util.Pair;
import com.nhaarman.listviewanimations.itemmanipulation.AnimateAdditionAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class InsertQueue<T> {
    private final AnimateAdditionAdapter.Insertable<T> mInsertable;
    private final Set<AtomicInteger> mActiveIndexes = new HashSet();
    private final List<Pair<Integer, T>> mPendingItemsToInsert = new ArrayList();

    public InsertQueue(AnimateAdditionAdapter.Insertable<T> insertable) {
        this.mInsertable = insertable;
    }

    public void insert(int index, T item) {
        if (this.mActiveIndexes.isEmpty() && this.mPendingItemsToInsert.isEmpty()) {
            this.mActiveIndexes.add(new AtomicInteger(index));
            this.mInsertable.add(index, item);
        } else {
            this.mPendingItemsToInsert.add(new Pair<>(Integer.valueOf(index), item));
        }
    }

    public void insert(Pair<Integer, T>... indexItemPair) {
        insert(Arrays.asList(indexItemPair));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void insert(List<Pair<Integer, T>> list) {
        if (this.mActiveIndexes.isEmpty() && this.mPendingItemsToInsert.isEmpty()) {
            for (Pair<Integer, T> pair : list) {
                for (AtomicInteger atomicInteger : this.mActiveIndexes) {
                    if (atomicInteger.intValue() >= ((Integer) pair.first).intValue()) {
                        atomicInteger.incrementAndGet();
                    }
                }
                this.mActiveIndexes.add(new AtomicInteger(((Integer) pair.first).intValue()));
                this.mInsertable.add(((Integer) pair.first).intValue(), pair.second);
            }
            return;
        }
        this.mPendingItemsToInsert.addAll(list);
    }

    public void clearActive() {
        this.mActiveIndexes.clear();
        insertPending();
    }

    public void removeActiveIndex(int index) {
        boolean found = false;
        Iterator<AtomicInteger> iterator = this.mActiveIndexes.iterator();
        while (iterator.hasNext() && !found) {
            if (iterator.next().get() == index) {
                iterator.remove();
                found = true;
            }
        }
        if (this.mActiveIndexes.isEmpty()) {
            insertPending();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void insertPending() {
        for (Pair<Integer, T> pair : this.mPendingItemsToInsert) {
            for (AtomicInteger atomicInteger : this.mActiveIndexes) {
                if (atomicInteger.intValue() >= ((Integer) pair.first).intValue()) {
                    atomicInteger.incrementAndGet();
                }
            }
            this.mActiveIndexes.add(new AtomicInteger(((Integer) pair.first).intValue()));
            this.mInsertable.add(((Integer) pair.first).intValue(), pair.second);
        }
        this.mPendingItemsToInsert.clear();
    }

    public Collection<Integer> getActiveIndexes() {
        HashSet<Integer> result = new HashSet<>();
        for (AtomicInteger i : this.mActiveIndexes) {
            result.add(Integer.valueOf(i.get()));
        }
        return result;
    }

    public List<Pair<Integer, T>> getPendingItemsToInsert() {
        return this.mPendingItemsToInsert;
    }
}

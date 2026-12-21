package androidx.databinding;

import android.view.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
interface ObservableReference<T> {
    void addListener(T t);

    WeakListener<T> getListener();

    void removeListener(T t);

    void setLifecycleOwner(LifecycleOwner lifecycleOwner);
}

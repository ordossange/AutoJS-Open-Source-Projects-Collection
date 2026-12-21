package android.support.v4.app;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface INotificationSideChannel extends IInterface {
    public static final String DESCRIPTOR;

    void cancel(String str, int i, String str2) throws RemoteException;

    void cancelAll(String str) throws RemoteException;

    void notify(String str, int i, String str2, Notification notification) throws RemoteException;

    public static class Default implements INotificationSideChannel {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Default.asBinder():android.os.IBinder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.support.v4.app.INotificationSideChannel
        public void cancel(java.lang.String r2, int r3, java.lang.String r4) throws android.os.RemoteException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Default.cancel(java.lang.String, int, java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.support.v4.app.INotificationSideChannel
        public void cancelAll(java.lang.String r2) throws android.os.RemoteException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Default.cancelAll(java.lang.String):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.support.v4.app.INotificationSideChannel
        public void notify(java.lang.String r2, int r3, java.lang.String r4, android.app.Notification r5) throws android.os.RemoteException {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Default.notify(java.lang.String, int, java.lang.String, android.app.Notification):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Default() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Default.<init>():void");
        }
    }

    public static abstract class Stub extends Binder implements INotificationSideChannel {
        static final int TRANSACTION_cancel = 2;
        static final int TRANSACTION_cancelAll = 3;
        static final int TRANSACTION_notify = 1;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.asBinder():android.os.IBinder");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public Stub() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                java.lang.String r0 = android.support.v4.app.INotificationSideChannel.Stub.DESCRIPTOR
                r1.attachInterface(r1, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public static android.support.v4.app.INotificationSideChannel asInterface(android.os.IBinder r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 != 0) goto L9
                r2 = 0
                return r2
            L9:
                java.lang.String r0 = android.support.v4.app.INotificationSideChannel.Stub.DESCRIPTOR
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L18
                boolean r1 = r0 instanceof android.support.v4.app.INotificationSideChannel
                if (r1 == 0) goto L18
                android.support.v4.app.INotificationSideChannel r0 = (android.support.v4.app.INotificationSideChannel) r0
                return r0
            L18:
                android.support.v4.app.INotificationSideChannel$Stub$Proxy r0 = new android.support.v4.app.INotificationSideChannel$Stub$Proxy
                r0.<init>(r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.asInterface(android.os.IBinder):android.support.v4.app.INotificationSideChannel");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.os.Binder
        public boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.String r0 = android.support.v4.app.INotificationSideChannel.Stub.DESCRIPTOR
                r1 = 1
                if (r4 < r1) goto L12
                r2 = 16777215(0xffffff, float:2.3509886E-38)
                if (r4 > r2) goto L12
                r5.enforceInterface(r0)
            L12:
                r2 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r4 != r2) goto L1b
                r6.writeString(r0)
                return r1
            L1b:
                if (r4 == r1) goto L40
                r0 = 2
                if (r4 == r0) goto L30
                r0 = 3
                if (r4 == r0) goto L28
                boolean r4 = super.onTransact(r4, r5, r6, r7)
                return r4
            L28:
                java.lang.String r4 = r5.readString()
                r3.cancelAll(r4)
                goto L57
            L30:
                java.lang.String r4 = r5.readString()
                int r6 = r5.readInt()
                java.lang.String r5 = r5.readString()
                r3.cancel(r4, r6, r5)
                goto L57
            L40:
                java.lang.String r4 = r5.readString()
                int r6 = r5.readInt()
                java.lang.String r7 = r5.readString()
                android.os.Parcelable$Creator r0 = android.app.Notification.CREATOR
                java.lang.Object r5 = android.support.v4.app.INotificationSideChannel._Parcel.access$000(r5, r0)
                android.app.Notification r5 = (android.app.Notification) r5
                r3.notify(r4, r6, r7, r5)
            L57:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }

        private static class Proxy implements INotificationSideChannel {
            private IBinder mRemote;

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            Proxy(android.os.IBinder r2) {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    r1.<init>()
                    r1.mRemote = r2
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.Proxy.<init>(android.os.IBinder):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    android.os.IBinder r0 = r1.mRemote
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.Proxy.asBinder():android.os.IBinder");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            public java.lang.String getInterfaceDescriptor() {
                /*
                    r1 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    java.lang.String r0 = android.support.v4.app.INotificationSideChannel.Stub.Proxy.DESCRIPTOR
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.Proxy.getInterfaceDescriptor():java.lang.String");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.support.v4.app.INotificationSideChannel
            public void notify(java.lang.String r3, int r4, java.lang.String r5, android.app.Notification r6) throws android.os.RemoteException {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = android.support.v4.app.INotificationSideChannel.Stub.Proxy.DESCRIPTOR     // Catch: java.lang.Throwable -> L26
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L26
                    r0.writeString(r3)     // Catch: java.lang.Throwable -> L26
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L26
                    r0.writeString(r5)     // Catch: java.lang.Throwable -> L26
                    r3 = 0
                    android.support.v4.app.INotificationSideChannel._Parcel.access$100(r0, r6, r3)     // Catch: java.lang.Throwable -> L26
                    android.os.IBinder r3 = r2.mRemote     // Catch: java.lang.Throwable -> L26
                    r4 = 0
                    r5 = 1
                    r3.transact(r5, r0, r4, r5)     // Catch: java.lang.Throwable -> L26
                    r0.recycle()
                    return
                L26:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.Proxy.notify(java.lang.String, int, java.lang.String, android.app.Notification):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.support.v4.app.INotificationSideChannel
            public void cancel(java.lang.String r3, int r4, java.lang.String r5) throws android.os.RemoteException {
                /*
                    r2 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = android.support.v4.app.INotificationSideChannel.Stub.Proxy.DESCRIPTOR     // Catch: java.lang.Throwable -> L23
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L23
                    r0.writeString(r3)     // Catch: java.lang.Throwable -> L23
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L23
                    r0.writeString(r5)     // Catch: java.lang.Throwable -> L23
                    android.os.IBinder r3 = r2.mRemote     // Catch: java.lang.Throwable -> L23
                    r4 = 0
                    r5 = 1
                    r1 = 2
                    r3.transact(r1, r0, r4, r5)     // Catch: java.lang.Throwable -> L23
                    r0.recycle()
                    return
                L23:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.Proxy.cancel(java.lang.String, int, java.lang.String):void");
            }

            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
                	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
                	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
                */
            @Override // android.support.v4.app.INotificationSideChannel
            public void cancelAll(java.lang.String r5) throws android.os.RemoteException {
                /*
                    r4 = this;
                    goto L5
                L1:
                    r0 = 1
                    if (r0 == 0) goto L1
                    goto L5
                L5:
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = android.support.v4.app.INotificationSideChannel.Stub.Proxy.DESCRIPTOR     // Catch: java.lang.Throwable -> L1d
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1d
                    r0.writeString(r5)     // Catch: java.lang.Throwable -> L1d
                    android.os.IBinder r5 = r4.mRemote     // Catch: java.lang.Throwable -> L1d
                    r1 = 0
                    r2 = 1
                    r3 = 3
                    r5.transact(r3, r0, r1, r2)     // Catch: java.lang.Throwable -> L1d
                    r0.recycle()
                    return
                L1d:
                    r5 = move-exception
                    r0.recycle()
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.Stub.Proxy.cancelAll(java.lang.String):void");
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 36
            r1 = 46
            java.lang.String r2 = "android$support$v4$app$INotificationSideChannel"
            java.lang.String r0 = r2.replace(r0, r1)
            android.support.v4.app.INotificationSideChannel.DESCRIPTOR = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel.<clinit>():void");
    }

    public static class _Parcel {
        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public _Parcel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel._Parcel.<init>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ java.lang.Object access$000(android.os.Parcel r1, android.os.Parcelable.Creator r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.Object r1 = readTypedObject(r1, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel._Parcel.access$000(android.os.Parcel, android.os.Parcelable$Creator):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        static /* synthetic */ void access$100(android.os.Parcel r1, android.os.Parcelable r2, int r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                writeTypedObject(r1, r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel._Parcel.access$100(android.os.Parcel, android.os.Parcelable, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static <T> T readTypedObject(android.os.Parcel r1, android.os.Parcelable.Creator<T> r2) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.readInt()
                if (r0 == 0) goto L10
                java.lang.Object r1 = r2.createFromParcel(r1)
                return r1
            L10:
                r1 = 0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel._Parcel.readTypedObject(android.os.Parcel, android.os.Parcelable$Creator):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private static <T extends android.os.Parcelable> void writeTypedObject(android.os.Parcel r1, T r2, int r3) {
            /*
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                if (r2 == 0) goto Lf
                r0 = 1
                r1.writeInt(r0)
                r2.writeToParcel(r1, r3)
                goto L13
            Lf:
                r2 = 0
                r1.writeInt(r2)
            L13:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.app.INotificationSideChannel._Parcel.writeTypedObject(android.os.Parcel, android.os.Parcelable, int):void");
        }
    }
}

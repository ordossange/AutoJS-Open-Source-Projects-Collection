package asg_com.android.apksig;

import java.security.PrivateKey;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class KeyConfig {
    public abstract <T> T match(Function<Jca, T> local, Function<Kms, T> kms);

    private KeyConfig() {
    }

    public static class Jca extends KeyConfig {
        public final PrivateKey privateKey;

        @Override // asg_com.android.apksig.KeyConfig
        public <T> T match(Function<Jca, T> function, Function<Kms, T> function2) {
            return (T) function.apply(this);
        }

        public Jca(PrivateKey privateKey) {
            super();
            this.privateKey = privateKey;
        }
    }

    public static class Kms extends KeyConfig {
        public final String keyAlias;
        public final String kmsType;

        @Override // asg_com.android.apksig.KeyConfig
        public <T> T match(Function<Jca, T> function, Function<Kms, T> function2) {
            return (T) function2.apply(this);
        }

        public Kms(String kmsType, String keyAlias) {
            super();
            this.kmsType = kmsType;
            this.keyAlias = keyAlias;
        }
    }
}

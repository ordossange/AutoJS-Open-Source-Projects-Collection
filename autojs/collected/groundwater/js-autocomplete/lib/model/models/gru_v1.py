import tensorflow as tf

def MakeModel(
    LINE_LENGTH,
    BATCH_SIZE,
    CONV_KERNEL  = 8,
    OUTPUT_DIM   = 2**16,
    EMBED_WORDS  = 2**16,
    EMBED_DIM    = 2**8,
    DROPOUT      = 0.2,
    ):
    i = tf.keras.Input(shape=(LINE_LENGTH,), batch_size=BATCH_SIZE, dtype='float16')

    x = tf.keras.layers.Embedding(EMBED_WORDS, EMBED_DIM)(i)    
    for _ in range(1):
        x = tf.keras.layers.GRU(EMBED_DIM)(x)
        # x = tf.keras.layers.MaxPooling1D()(x)
    
    # x = tf.keras.layers.GlobalMaxPool1D()(x)
    for _ in range(1):
        x = tf.keras.layers.Dense(EMBED_DIM, activation='relu')(x)
        x = tf.keras.layers.Dropout(DROPOUT)(x)

    z = tf.keras.layers.Dense(OUTPUT_DIM, activation='softmax')(x)

    model=tf.keras.Model(inputs=i, outputs=z)
    
    return model
    
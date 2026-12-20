import tensorflow as tf

def MakeModel(
    LINE_LENGTH,
    CONV_KERNEL  = 8,
    OUTPUT_DIM   = 2**16,
    EMBED_WORDS  = 2**16,
    EMBED_DIM    = 8**2,
    DROPOUT      = 0.2,
    ):
    print('CONV_KERNEL (%d)' % CONV_KERNEL)
    print('OUTPUT_DIM (%d)' % OUTPUT_DIM)
    print('EMBED_WORDS (%d)' % EMBED_WORDS)
    print('EMBED_DIM (%.2f)' % EMBED_DIM)
    print('DROPOUT (%d)' % DROPOUT)

    model = tf.keras.Sequential()
    model.add(tf.keras.layers.Embedding(EMBED_WORDS, EMBED_DIM, input_shape=(LINE_LENGTH, )))
    model.add(tf.keras.layers.Conv1D(EMBED_DIM, CONV_KERNEL, activation='relu', padding='same', ))
    model.add(tf.keras.layers.MaxPooling1D())
    model.add(tf.keras.layers.Conv1D(EMBED_DIM, CONV_KERNEL, activation='relu', padding='same', ))
    model.add(tf.keras.layers.GlobalMaxPool1D())
    model.add(tf.keras.layers.Dense(EMBED_DIM, activation='relu'))
    model.add(tf.keras.layers.Dropout(DROPOUT))
    model.add(tf.keras.layers.Dense(OUTPUT_DIM, activation='softmax'))
    return model

import tensorflow as tf

def MakeModel(
    LINE_LENGTH,
    BATCH_SIZE,
    CONV_KERNEL  = 8,
    OUTPUT_DIM   = 2**22,
    EMBED_WORDS  = 2**22,
    EMBED_DIM    = 2**8,
    DROPOUT      = 0.2,
    ):
    i = tf.keras.Input(shape=(LINE_LENGTH,), batch_size=BATCH_SIZE, dtype='float16')

    x = tf.keras.layers.Embedding(EMBED_WORDS, EMBED_DIM)(i)    
    for _ in range(7):
        x = tf.keras.layers.Conv1D(EMBED_DIM, CONV_KERNEL, activation='relu', padding='same', )(x)
        x = tf.keras.layers.MaxPooling1D()(x)
    x = tf.keras.layers.GlobalMaxPool1D()(x)

    for _ in range(16):
        x = tf.keras.layers.Dense(EMBED_DIM, activation='relu')(x)
        x = tf.keras.layers.Dropout(DROPOUT)(x)
    z = tf.keras.layers.Dense(OUTPUT_DIM, activation='softmax')(x)

    model=tf.keras.Model(inputs=i, outputs=z)
    
    return model

# 5, 32
# 976/976 [==============================] - 1499s 2s/step - loss: 4.9646 - top: 0.1000 - top5: 0.3652 - top10: 0.5312 - top100: 0.8120

# 1, 1
# 976/976 [==============================] - 818s 838ms/step - loss: 3.4911 - top: 0.3461 - top5: 0.5886 - top10: 0.6763 - top100: 0.8561

# 5, 1
# 976/976 [==============================] - 1451s 1s/step - loss: 3.5809 - top: 0.3192 - top5: 0.5574 - top10: 0.6497 - top100: 0.8420

# T4
# 244/244 [==============================] - 412s 2s/step - loss: 5.8160 - sparse_categorical_accuracy: 0.0863     

# ./lib/model/train.py --train ./var/data/latest.tfrec --epoch-size 1000000 --batch-size 1024 --slices-size 256
# 976/976 [==============================] - 461s 472ms/step - loss: 3.8305 - sparse_categorical_accuracy: 0.2906 

# ./lib/model/train.py --train ./var/data/latest.tfrec --epoch-size 1000000 --batch-size 1024 --slices-size 512
# 976/976 [==============================] - 1398s 1s/step - loss: 4.2890 - sparse_categorical_accuracy: 0.2026

# npm run bench256 -- --model conv_v3 --save var/models/conv_v3.model.hdf5 --history var/models/conv_v3.history.pickle

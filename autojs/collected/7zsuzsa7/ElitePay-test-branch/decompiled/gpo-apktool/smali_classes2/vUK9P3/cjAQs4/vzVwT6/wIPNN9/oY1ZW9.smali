.class public final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;
.super Ljava/lang/Object;
.source "BeepManager.java"

# interfaces
.implements Landroid/media/MediaPlayer$OnCompletionListener;
.implements Landroid/media/MediaPlayer$OnErrorListener;
.implements Ljava/io/Closeable;


# static fields
.field private static final BEEP_VOLUME:F = 0.1f

.field private static final TAG:Ljava/lang/String;

.field private static final VIBRATE_DURATION:J = 0xc8L


# instance fields
.field private final activity:Landroid/app/Activity;

.field private mediaPlayer:Landroid/media/MediaPlayer;

.field private playBeep:Z

.field private vibrate:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDxi"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 51
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->activity:Landroid/app/Activity;

    const/4 p1, 0x0

    .line 53
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;

    .line 54
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->updatePrefs()V

    return-void
.end method

.method private xu0RW4(Landroid/content/Context;)Landroid/media/MediaPlayer;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 101
    :goto_0
    new-instance v6, Landroid/media/MediaPlayer;

    invoke-direct {v6}, Landroid/media/MediaPlayer;-><init>()V

    const/4 v0, 0x3

    .line 102
    invoke-virtual {v6, v0}, Landroid/media/MediaPlayer;->setAudioStreamType(I)V

    .line 103
    invoke-virtual {v6, p0}, Landroid/media/MediaPlayer;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    .line 104
    invoke-virtual {v6, p0}, Landroid/media/MediaPlayer;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V

    .line 106
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const/high16 v0, 0x7f100000

    .line 107
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    :try_start_1
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v1

    .line 110
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v2

    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v4

    move-object v0, v6

    .line 109
    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaPlayer;->setDataSource(Ljava/io/FileDescriptor;JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    :try_start_2
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->close()V

    const p1, 0x3dcccccd    # 0.1f

    .line 114
    invoke-virtual {v6, p1, p1}, Landroid/media/MediaPlayer;->setVolume(FF)V

    .line 115
    invoke-virtual {v6}, Landroid/media/MediaPlayer;->prepare()V

    return-object v6

    :catchall_0
    move-exception v0

    .line 112
    invoke-virtual {p1}, Landroid/content/res/AssetFileDescriptor;->close()V

    .line 113
    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception p1

    .line 118
    sget-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->TAG:Ljava/lang/String;

    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 119
    invoke-virtual {v6}, Landroid/media/MediaPlayer;->release()V

    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method public declared-synchronized close()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 147
    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;

    if-eqz v0, :cond_1

    .line 148
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->release()V

    const/4 v0, 0x0

    .line 149
    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 151
    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public onCompletion(Landroid/media/MediaPlayer;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    .line 127
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->seekTo(I)V

    return-void
.end method

.method public declared-synchronized onError(Landroid/media/MediaPlayer;II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    const/16 p3, 0x64

    if-ne p2, p3, :cond_1

    .line 135
    :try_start_0
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->activity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    goto :goto_1

    .line 138
    :cond_1
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->release()V

    const/4 p1, 0x0

    .line 139
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;

    .line 140
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->updatePrefs()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    :goto_1
    monitor-exit p0

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized playBeepSoundAndVibrate()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 84
    :try_start_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->playBeep:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;

    if-eqz v0, :cond_1

    .line 85
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->start()V

    .line 87
    :cond_1
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->vibrate:Z

    if-eqz v0, :cond_2

    .line 88
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->activity:Landroid/app/Activity;

    const-string v1, "vibrator"

    .line 89
    invoke-virtual {v0, v1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Vibrator;

    const-wide/16 v1, 0xc8

    .line 90
    invoke-virtual {v0, v1, v2}, Landroid/os/Vibrator;->vibrate(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    :cond_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public setPlayBeep(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 59
    :goto_0
    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->playBeep:Z

    return-void
.end method

.method public setVibrate(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 64
    :goto_0
    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->vibrate:Z

    return-void
.end method

.method public declared-synchronized updatePrefs()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    monitor-enter p0

    .line 70
    :try_start_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->playBeep:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;

    if-nez v0, :cond_1

    .line 74
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->activity:Landroid/app/Activity;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 75
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->activity:Landroid/app/Activity;

    invoke-direct {p0, v0}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->xu0RW4(Landroid/content/Context;)Landroid/media/MediaPlayer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/oY1ZW9;->mediaPlayer:Landroid/media/MediaPlayer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

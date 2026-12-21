.class LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/media/MediaPlayer$OnPreparedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

.field final synthetic val$mediaController:Landroid/widget/MediaController;

.field final synthetic val$seekBarVideo:[Landroid/widget/SeekBar;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;[Landroid/widget/SeekBar;Landroid/widget/MediaController;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->val$seekBarVideo:[Landroid/widget/SeekBar;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->val$mediaController:Landroid/widget/MediaController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPrepared(Landroid/media/MediaPlayer;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const-string v0, "DDeAo"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeAi"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeAC"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2, v0, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->val$seekBarVideo:[Landroid/widget/SeekBar;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->val$mediaController:Landroid/widget/MediaController;

    invoke-virtual {v1, p1}, Landroid/widget/MediaController;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/SeekBar;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->val$seekBarVideo:[Landroid/widget/SeekBar;

    aget-object p1, p1, v1

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;)V

    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    invoke-virtual {p1}, Landroid/widget/VideoView;->start()V

    return-void
.end method

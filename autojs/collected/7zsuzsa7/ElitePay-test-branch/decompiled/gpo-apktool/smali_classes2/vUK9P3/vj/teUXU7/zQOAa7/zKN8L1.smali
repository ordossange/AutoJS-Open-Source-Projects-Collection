.class public LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static aqsYn8(Landroid/content/Context;)Landroid/view/View;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p0

    const v0, 0x7f0c0192

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method public static getEmptyView(Landroid/content/Context;)Landroid/view/View;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p0

    const v0, 0x7f0c0132

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method public static hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p0, "DD07j"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_PULLUP:Ljava/lang/String;

    const-string p0, "DD07b"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_RELEASE:Ljava/lang/String;

    const-string p0, "DD07N"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_LOADING:Ljava/lang/String;

    const-string p0, "DD08s"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_REFRESHING:Ljava/lang/String;

    const-string p0, "DD08n"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_FINISH:Ljava/lang/String;

    const-string p0, "DD08D"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_FAILED:Ljava/lang/String;

    const-string p0, "DD087"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;->REFRESH_FOOTER_ALLLOADED:Ljava/lang/String;

    return-void
.end method

.method public static yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    :goto_1
    return-void
.end method

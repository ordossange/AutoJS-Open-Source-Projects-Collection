.class Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$1;
.super Ljava/lang/Object;
.source "PDFPagerAdapter.java"

# interfaces
.implements Luk/co/senab/photoview/PhotoViewAttacher$OnPhotoTapListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;


# direct methods
.method constructor <init>(Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 71
    :goto_0
    iput-object p1, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$1;->this$0:Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPhotoTap(Landroid/view/View;FF)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 74
    :goto_0
    iget-object p2, p0, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter$1;->this$0:Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;

    iget-object p2, p2, Les/voghdev/pdfviewpager/library/adapter/PDFPagerAdapter;->pageClickListener:Landroid/view/View$OnClickListener;

    invoke-interface {p2, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    return-void
.end method

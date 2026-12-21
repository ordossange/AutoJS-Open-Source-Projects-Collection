.class public LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;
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

.method public static loseFocus(Landroid/widget/EditText;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->setFocusable(Z)V

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->setFocusableInTouchMode(Z)V

    invoke-virtual {p0}, Landroid/widget/EditText;->requestFocus()Z

    return-void
.end method

.method public static rIVks7(Ljava/lang/String;Landroid/widget/RadioGroup;Landroid/widget/RadioGroup;Landroid/widget/RadioGroup;Landroid/widget/RadioGroup;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_d

    if-eqz p1, :cond_d

    if-nez p2, :cond_1

    goto/16 :goto_1

    :cond_1
    const-string v0, "DD08K"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eqz v0, :cond_2

    invoke-virtual {p1, v1}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_2
    const-string v0, "DD08J"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_3

    invoke-virtual {p1, v3}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_3
    const-string v0, "DD084"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_4

    invoke-virtual {p1, v4}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_4
    const-string v0, "DD08w"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p2, v1}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p2, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_5
    const-string v0, "DD081"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p2, v3}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p2, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_6
    const-string v0, "DD08R"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p2, v4}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p2, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_7
    const-string v0, "DD08W"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p3, v1}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p3, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto/16 :goto_1

    :cond_8
    const-string v0, "DD08U"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p3, v3}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p3, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :cond_9
    const-string v0, "DD08f"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p3, v4}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p3, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :cond_a
    const-string v0, "DD08G"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p4, v1}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p4, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :cond_b
    const-string v0, "DD08Z"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_c

    invoke-virtual {p4, v3}, Landroid/widget/RadioGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-virtual {p4, p0}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    goto :goto_1

    :cond_c
    invoke-virtual {p1, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p2, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p3, v2}, Landroid/widget/RadioGroup;->check(I)V

    invoke-virtual {p4, v2}, Landroid/widget/RadioGroup;->check(I)V

    :cond_d
    :goto_1
    return-void
.end method

.method public static showSoftInput(Landroid/widget/EditText;Landroid/content/Context;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->setFocusable(Z)V

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->setFocusableInTouchMode(Z)V

    invoke-virtual {p0}, Landroid/widget/EditText;->requestFocus()Z

    const-string v0, "DD08z"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/inputmethod/InputMethodManager;

    new-instance v0, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3$1;

    invoke-direct {v0, p1, p0}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3$1;-><init>(Landroid/view/inputmethod/InputMethodManager;Landroid/widget/EditText;)V

    const-wide/16 v1, 0xc8

    invoke-virtual {p0, v0, v1, v2}, Landroid/widget/EditText;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public static wNWh93(Landroid/widget/EditText;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->setFocusable(Z)V

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->setFocusableInTouchMode(Z)V

    invoke-virtual {p0}, Landroid/widget/EditText;->requestFocus()Z

    return-void
.end method

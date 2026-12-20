package org.openmobile.agent;
public class SearchLocatorHostTest {
    static int checks;
    static final int[] W={0,0,1200,800}, TOP={20,20,240,85}, BOTTOM={20,700,1100,780};
    static void check(boolean b,String message){if(!b)throw new AssertionError(message);checks++;}
    static int score(String l,String id,String h,boolean edit,boolean active,boolean adapter,int[] bounds){
        return SearchLocator.score(l,id,h,edit?"android.widget.EditText":"android.widget.ImageView",
            active,edit,!edit,edit,adapter,bounds,W,edit);
    }
    public static void main(String[] args){
        check(score("搜索","","",false,true,false,TOP)>0,"standard text");
        check(score("","","搜索联系人",true,true,false,TOP)>0,"hint only editor");
        check(score("","com.tencent.mobileqq:id/search_icon","",false,true,false,TOP)>0,"icon ID");
        check(score("","com.example:id/queryInput","",true,true,false,TOP)>0,"camel case query editor");
        check(score("","","",false,true,false,TOP)==0,"unlabelled cannot guess by geometry");
        check(score("","com.search.example:id/unknown","",false,true,false,TOP)==0,"package name not search signal");
        check(score("","com.tencent.mm:id/obfuscated","",false,true,true,TOP)>0,"versioned adapter");
        check(score("搜索","","",false,false,false,TOP)==0,"disabled");
        check(score("搜索","","",false,true,false,BOTTOM)==0,"bottom composer");
        check(score("","search_clear","",false,true,false,TOP)==0,"clear icon");
        check(score("搜索聊天记录","search","",false,true,false,TOP)==0,"history");
        check(score("请输入验证码","search","请输入验证码",true,true,false,TOP)==0,"protected hint");
        check(score("搜索结果","search_results","",false,true,false,TOP)==0,"result heading");
        check(score("","search_input","",true,true,false,new int[]{-1,0,40,40})==0,"outside window");
        check(score("","search_input","",true,true,false,new int[]{0,0,1200,800})==0,"whole window");
        check(score("今天我们去搜索资料","","",false,true,false,TOP)==0,"chat message is not control");
        check(SearchLocator.searchLabel("搜索 · Search"),"OCR standard");
        check(!SearchLocator.searchLabel("搜索历史"),"OCR rejects history");
        check(!SearchLocator.unique(75,70),"ambiguity");
        check(SearchLocator.unique(90,65),"distinct candidate");
        check(SearchLocator.unique(50,0),"single candidate");
        check(!SearchLocator.unique(0,0),"no match");
        check(SearchLocator.score("搜索","","","TextView",true,false,false,false,false,TOP,W,true)==0,"entry and real editor differ");
        System.out.println("SearchLocatorHostTest: "+checks+" assertions passed");
    }
}

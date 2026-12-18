package com.sherif.masrofaty;
import android.app.*;import android.os.*;import android.content.*;import android.database.*;import android.database.sqlite.*;import android.graphics.*;import android.graphics.drawable.*;import android.view.*;import android.widget.*;import java.text.*;import java.util.*;
public class MainActivity extends Activity{
 DB db;LinearLayout root,list;TextView balance,income,expense;EditText amount,note;Spinner type;int navy=0xff071a2b,panel=0xff102b41,blue=0xff1688b8,white=0xfff4f8fc;
 int dp(float n){return (int)(n*getResources().getDisplayMetrics().density+.5f);}
 GradientDrawable shape(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(dp(r));return d;}
 LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
 TextView txt(String s,int z,int c){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);return t;}
 public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(navy);getWindow().setNavigationBarColor(navy);db=new DB(this);build();}
 void build(){
  ScrollView sc=new ScrollView(this);root=col();root.setPadding(dp(16),dp(22),dp(16),dp(30));root.setBackgroundColor(navy);sc.addView(root);setContentView(sc);
  TextView title=txt("مصروفاتي",28,white);title.setTypeface(null,1);root.addView(title);root.addView(txt("إدارة دخلك ومصاريفك بسهولة",14,0xffb9d7e9));
  LinearLayout hero=col();hero.setPadding(dp(18),dp(15),dp(18),dp(15));hero.setBackground(shape(0xff0d5275,20));LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,dp(112));hp.topMargin=dp(18);root.addView(hero,hp);hero.addView(txt("الرصيد الحالي",14,0xffd2eaf6));balance=txt("0 ج.م",30,white);balance.setTypeface(null,1);hero.addView(balance);
  LinearLayout stats=new LinearLayout(this);stats.setPadding(0,dp(14),0,dp(14));root.addView(stats);income=txt("الدخل\n0 ج.م",16,0xff70ddb0);expense=txt("المصروفات\n0 ج.م",16,0xffffbd72);stat(stats,income);stat(stats,expense);
  LinearLayout form=col();form.setPadding(dp(14),dp(14),dp(14),dp(14));form.setBackground(shape(panel,18));root.addView(form);TextView h=txt("إضافة حركة مالية",18,white);h.setTypeface(null,1);form.addView(h);
  type=new Spinner(this);type.setAdapter(new ArrayAdapter<String>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"مصروف","دخل"}));form.addView(type);
  amount=new EditText(this);amount.setSingleLine();amount.setHint("المبلغ بالجنيه");amount.setInputType(8194);input(amount);form.addView(amount);
  note=new EditText(this);note.setSingleLine();note.setHint("البيان: طعام، مواصلات، مرتب");input(note);form.addView(note);
  Button add=new Button(this);add.setText("إضافة الحركة");add.setTextColor(white);add.setBackgroundTintList(android.content.res.ColorStateList.valueOf(blue));form.addView(add);
  add.setOnClickListener(v->{try{double n=Double.parseDouble(amount.getText().toString());if(n<=0)throw new Exception();db.add(type.getSelectedItemPosition(),n,note.getText().toString(),System.currentTimeMillis());amount.setText("");note.setText("");refresh();}catch(Exception e){amount.setError("اكتب مبلغ صحيح");}});
  TextView hist=txt("سجل الحركات",19,white);hist.setTypeface(null,1);LinearLayout.LayoutParams ml=new LinearLayout.LayoutParams(-1,-2);ml.topMargin=dp(22);ml.bottomMargin=dp(8);root.addView(hist,ml);
  list=col();list.setPadding(dp(13),dp(8),dp(13),dp(8));list.setBackground(shape(panel,18));root.addView(list);refresh();
 }
 void stat(LinearLayout p,TextView t){t.setGravity(17);t.setBackground(shape(panel,15));LinearLayout.LayoutParams x=new LinearLayout.LayoutParams(0,dp(72),1);x.setMargins(dp(4),0,dp(4),0);p.addView(t,x);}
 void input(EditText e){e.setTextColor(white);e.setHintTextColor(0xff9bb7ca);e.setPadding(dp(12),dp(8),dp(12),dp(8));e.setBackground(shape(0xff092237,10));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(51));p.topMargin=dp(7);e.setLayoutParams(p);}
 String money(double n){return new DecimalFormat("#,##0.##").format(n)+" ج.م";}
 void refresh(){double[] a=db.totals();balance.setText(money(a[0]-a[1]));income.setText("الدخل\n"+money(a[0]));expense.setText("المصروفات\n"+money(a[1]));list.removeAllViews();Cursor c=db.getReadableDatabase().rawQuery("SELECT id,kind,amount,note,created FROM moves ORDER BY id DESC",null);
  if(c.getCount()==0){TextView e=txt("لسه مفيش حركات مالية",14,0xffa9c2d4);e.setGravity(17);e.setPadding(0,dp(20),0,dp(20));list.addView(e);}
  while(c.moveToNext()){final int id=c.getInt(0),k=c.getInt(1);double v=c.getDouble(2);String memo=c.getString(3);String date=new SimpleDateFormat("dd/MM/yyyy",new Locale("ar")).format(new Date(c.getLong(4)));
   LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(0,dp(9),0,dp(9));LinearLayout info=col();info.addView(txt(memo.isEmpty()?"بدون بيان":memo,15,white));info.addView(txt(date+" · "+(k==0?"مصروف":"دخل"),12,0xffa9c2d4));row.addView(info,new LinearLayout.LayoutParams(0,-2,1));row.addView(txt((k==0?"− ":"+ ")+money(v),14,k==0?0xffffbd72:0xff70ddb0));
   Button del=new Button(this);del.setText("حذف");del.setTextSize(10);del.setMinWidth(0);del.setTextColor(white);del.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xff75414a));row.addView(del);del.setOnClickListener(w->new AlertDialog.Builder(this).setMessage("حذف الحركة؟").setNegativeButton("إلغاء",null).setPositiveButton("حذف",(d,z)->{db.remove(id);refresh();}).show());list.addView(row);View line=new View(this);line.setBackgroundColor(0xff29465b);list.addView(line,new LinearLayout.LayoutParams(-1,dp(1)));
  }c.close();
 }
 static class DB extends SQLiteOpenHelper{DB(Context c){super(c,"masrofaty.db",null,1);}public void onCreate(SQLiteDatabase d){d.execSQL("CREATE TABLE moves(id INTEGER PRIMARY KEY AUTOINCREMENT,kind INTEGER,amount REAL,note TEXT,created INTEGER)");}public void onUpgrade(SQLiteDatabase d,int a,int b){}void add(int k,double a,String n,long t){ContentValues v=new ContentValues();v.put("kind",k);v.put("amount",a);v.put("note",n);v.put("created",t);getWritableDatabase().insert("moves",null,v);}void remove(int id){getWritableDatabase().delete("moves","id=?",new String[]{""+id});}double[] totals(){double[] x={0,0};Cursor c=getReadableDatabase().rawQuery("SELECT kind,SUM(amount) FROM moves GROUP BY kind",null);while(c.moveToNext())x[c.getInt(0)]=c.getDouble(1);c.close();return x;}}
}

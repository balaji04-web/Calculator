import java.io.*;
import java.util.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
class Cal extends Frame implements ActionListener 
{
TextField t;
Label l1;
Button b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15,b16;
Cal()
{
l1=new Label("CREATED BY BALAJI...");
l1.setBounds(20,10,150,100);

t=new TextField("0");
t.setBounds(200,50,180,50);

b0=new Button("0");
b0.setBounds(200,120,25,25);
b0.addActionListener(this);

b1=new Button("1");
b1.setBounds(250,120,25,25);
b1.addActionListener(this);

b2=new Button("2");
b2.setBounds(300,120,25,25);
b2.addActionListener(this);

b3=new Button("3");
b3.setBounds(350,120,25,25);
b3.addActionListener(this);

b4=new Button("4");
b4.setBounds(200,170,25,25);
b4.addActionListener(this);

b5=new Button("5");
b5.setBounds(250,170,25,25);
b5.addActionListener(this);

b6=new Button("6");
b6.setBounds(300,170,25,25);
b6.addActionListener(this);

b7=new Button("7");
b7.setBounds(350,170,25,25);
b7.addActionListener(this);

b8=new Button("8");
b8.setBounds(200,220,25,25);
b8.addActionListener(this);

b9=new Button("9");
b9.setBounds(250,220,25,25);
b9.addActionListener(this);

b10=new Button("+");
b10.setBounds(300,220,25,25);
b10.addActionListener(this);

b11=new Button("-");
b11.setBounds(350,220,25,25);
b11.addActionListener(this);

b12=new Button("*");
b12.setBounds(200,270,25,25);
b12.addActionListener(this);

b13=new Button("/");
b13.setBounds(250,270,25,25);
b13.addActionListener(this);

b14=new Button("C");
b14.setBounds(300,270,25,25);
b14.addActionListener(this);

b15=new Button("=");
b15.setBounds(350,270,25,25);
b15.addActionListener(this);

b16=new Button("BLUE");
b16.setBounds(200,320,200,25);
b16.addActionListener(this);

add(l1);
add(t);
add(b0);
add(b1);
add(b2);
add(b3);
add(b4);
add(b5);
add(b6);
add(b7);
add(b8);
add(b9);
add(b10);
add(b11);
add(b12);
add(b13);
add(b14);
add(b15); 

setLayout(null);
setTitle("BASIC CALCULATOR");
setSize(500,450);
setVisible(true);
}

public void actionPerformed(ActionEvent e)
{
if(e.getSource()==b0)
{
String exp=t.getText();
exp+="0";
t.setText(exp);
}

if(e.getSource()==b1)
{
String exp=t.getText();
exp+="1";
t.setText(exp);
}

if(e.getSource()==b2)
{
String exp=t.getText();
exp+="2";
t.setText(exp);
}

if(e.getSource()==b3)
{
String exp=t.getText();
exp+="3";
t.setText(exp);
}

if(e.getSource()==b4)
{
String exp=t.getText();
exp+="4";
t.setText(exp);
}

if(e.getSource()==b5)
{
String exp=t.getText();
exp+="5";
t.setText(exp);
}

if(e.getSource()==b6)
{
String exp=t.getText();
exp+="6";
t.setText(exp);
}

if(e.getSource()==b7)
{
String exp=t.getText();
exp+="7";
t.setText(exp);
}

if(e.getSource()==b8)
{
String exp=t.getText();
exp+="8";
t.setText(exp);
}

if(e.getSource()==b9)
{
String exp=t.getText();
exp+="9";
t.setText(exp);
}

if(e.getSource()==b10)
{
String exp=t.getText();
exp+="+";
t.setText(exp);
}

if(e.getSource()==b11)
{
String exp=t.getText();
exp+="-";
t.setText(exp);
}

if(e.getSource()==b12)
{
String exp=t.getText();
exp+="*";
t.setText(exp);
}

if(e.getSource()==b13)
{
String exp=t.getText();
exp+="/";
t.setText(exp);
}

if(e.getSource()==b14)
{
t.setText("0");
}

/*VERY IMPORTAN IN THIS PROGRAM*/
if(e.getSource()==b15)
{
int a,b,i;
char opt='+';  //inbuilt opt="+";
String exp=t.getText();
String tempA="",tempB="";  //don't give any gap in between strings; 
for(i=0;i<exp.length();i++)
{
if(Character.isDigit(exp.charAt(i)))
{
tempA+=exp.charAt(i);
}
else
{
opt =exp.charAt(i);
break;
}
}
tempB=exp.substring(i+1);  //is used to store the values after the opt;
a=Integer.parseInt(tempA);
b=Integer.parseInt(tempB);
int result=0;

switch(opt)
{
case'+':
result=a+b;
break;

case'-':
result=a-b;
break;

case'*':
result=a*b;
break;

case'/':
result=a/b;
break;
}
t.setText(String.valueOf(result));
}
}
/*MUST STUDY THIS PART AGAIN AND AGAIN*/
}
public class Calculator
{
public static void main(String args[])
{
Cal c=new Cal();
c.addWindowListener(new WindowAdapter()
{
public void windowClosing(WindowEvent e)
{
System.exit(0);
}
});
}
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gf.project_q2;

/**
 *
 * @author pc
 */
public class customer {
    private String cid;
    private String name;
    private String num;    

public customer(String cid, String name,String num) {
    this.cid=cid;
    this.name=name;
    this.num=num;
}
public String getcid() {
    return cid;
}
public String getname(){
    return name;
}
public String getnum() {
    return num;
}
public void setid(String cid) {
    this.cid=cid;
}
public void setname(String name) {
    this.name=name;
}
public void setnum(String num) {
    this.num=num;
}
    @Override
    public String toString() {
    return "id :" + cid + "|name :" + name + "|phone" + num;
}






















}
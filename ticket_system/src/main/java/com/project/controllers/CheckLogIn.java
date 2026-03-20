package com.project.controllers;

import com.project.view.LoginPage;
import com.project.model.Members;

public class CheckLogIn {
    
    //รับ reference ของ view เอา parameter เป็น LoginPage 
    private LoginPage view;

    

    private final String userID = "001";

    public CheckLogIn(LoginPage view){
        this.view = view;
    }

    public String getUserID(){
        return userID;
    }

    

    // public void Login(String username, String password) {
    //     for (Members m : FetchMember.getAllMembers()) {
    //         if (username.equals(m.getMemberUsername()) && password.equals(m.getMemberPassword())) {
    //             //ส่งข้อมูล member ที่ login สำเร็จไปที่ controller เพื่อเก็บไว้ใช้ในหน้าอื่นๆ
    //             //ส่งข้อความว่า login สำเร็จและ role ของ user นั้นๆไปที่ view เพื่อแสดงข้อความและเปลี่ยนหน้า
    //             //ถ้า role เป็น admin ให้เปลี่ยนหน้าไปที่ admin page ถ้าเป็น technician ให้เปลี่ยนหน้าไปที่ technician page (พร้อมส่งTech ID controller.showTechnicianPage("004"));)
    //         }
    //         //ถ้า loop จบแล้วไม่มี username password ตรงกับข้อมูลใน json ให้ส่งข้อความว่า login ไม่สำเร็จไปที่ view เพื่อแสดงข้อความ

    //     }
       
    // }

}

package com.example.demo.pojo;


import lombok.Data;

@Data
public class administrator {
    private Integer id;
    private String unionId;
    private String name;
    private Integer isdelete;
    private String phone;

//    public administrator() {
//    }
//
//    public administrator(Integer id, String unionId, String name, Integer isdelete, String phone) {
//        this.id = id;
//        this.unionId = unionId;
//        this.name = name;
//        this.isdelete = isdelete;
//        this.phone = phone;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getUnionId() {
//        return unionId;
//    }
//
//    public void setUnionId(String unionId) {
//        this.unionId = unionId;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public Integer getIsdelete() {
//        return isdelete;
//    }
//
//    public void setIsdelete(Integer isdelete) {
//        this.isdelete = isdelete;
//    }
//
//    public String getPhone() {
//        return phone;
//    }
//
//    public void setPhone(String phone) {
//        this.phone = phone;
//    }
//
//    @Override
//    public String toString() {
//        return "User{" +
//                "id=" + id +
//                ", unionId='" + unionId + '\'' +
//                ", name='" + name + '\'' +
//                ", isdelete=" + isdelete +
//                ", phone='" + phone + '\'' +
//                '}';
//    }
}

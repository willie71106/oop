/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Krs {
    private int idKrs;
    private int idUser;
    private String tanggalKrs;
    private String tahunAjaran;
    private int semester;
    private String status;

    public int getIdKrs() {
        return idKrs;
    }

    public void setIdKrs(int idKrs) {
        this.idKrs = idKrs;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getTanggalKrs() {
        return tanggalKrs;
    }

    public void setTanggalKrs(String tanggalKrs) {
        this.tanggalKrs = tanggalKrs;
    }

    public String getTahunAjaran() {
        return tahunAjaran;
    }

    public void setTahunAjaran(String tahunAjaran) {
        this.tahunAjaran = tahunAjaran;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

package br.com.allyson.easyjobs.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String desc;
    private String req;
    private String company_name;
    private String job_URL;
    private Platforms platform;

    public Job(String name, String desc, String req, String company_name, String job_URL, Platforms platform) {
        this.name = name;
        this.desc = desc;
        this.req = req;
        this.company_name = company_name;
        this.job_URL = job_URL;
        this.platform = platform;
    }

    public Job() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getReq() {
        return req;
    }

    public void setReq(String req) {
        this.req = req;
    }

    public String getCompany_name() {
        return company_name;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    public String getJob_URL() {
        return job_URL;
    }

    public void setJob_URL(String job_URL) {
        this.job_URL = job_URL;
    }

    public Platforms getPlatform() {
        return platform;
    }

    public void setPlatform(Platforms platform) {
        this.platform = platform;
    }
}

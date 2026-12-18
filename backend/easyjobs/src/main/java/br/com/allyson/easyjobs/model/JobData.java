package br.com.allyson.easyjobs.model;

public record JobData(String name, String description, String req, String company_name, String jobUrl, Platforms platform) {
}

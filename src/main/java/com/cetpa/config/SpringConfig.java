package com.cetpa.config;

import java.util.Properties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;


@Configuration
@ComponentScan(basePackages = "com.cetpa")
@EnableWebMvc
public class SpringConfig implements WebMvcConfigurer
{
	public SpringConfig() {
		System.out.println("Spring config created!");
	}
	@Bean
	ViewResolver getResolver()
	{
		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
	    viewResolver.setPrefix("/WEB-INF/templates/");
	    viewResolver.setSuffix(".jsp");
	    return viewResolver;
	}
	
	@Bean
	LocalSessionFactoryBean getFactory()
	{
		LocalSessionFactoryBean factoryBean = new LocalSessionFactoryBean();
		factoryBean.setDataSource(getDataSource());
		factoryBean.setHibernateProperties(getProperties());
		factoryBean.setPackagesToScan("com.cetpa.entity");
		return factoryBean;
	}
	private DriverManagerDataSource getDataSource()
	{
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dataSource.setUrl("jdbc:mysql://localhost:3306/mvc2?createDatabaseIfNotExist=true");
		dataSource.setUsername("root");
		dataSource.setPassword("@Abhi1122");
		return dataSource;
	}
	private Properties getProperties()
	{
		Properties p = new Properties();
		p.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		p.put("hibernate.hbm2ddl.auto", "update");
		p.put("hibernate.show_sql", "true");
		return p;
	}

}

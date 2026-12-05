package com.junyizhu.mitdata.config;

import com.baomidou.mybatisplus.spring.MybatisSqlSessionFactoryBean;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@MapperScan(
        basePackages = "com.junyizhu.mitdata.mapper.emp",
        sqlSessionTemplateRef = "empSqlSessionTemplate"
)
public class EmployeeMybatisConfig {

    @Bean("empDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.employees")
    public DataSource empDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Bean("empSqlSessionFactory")
    public SqlSessionFactory empSqlSessionFactory(
            @Qualifier("empDataSource") DataSource dataSource,
            MybatisPlusConfig mybatisPlusConfig
            )
            throws Exception {

        MybatisSqlSessionFactoryBean factoryBean =
                new MybatisSqlSessionFactoryBean();


        factoryBean.setDataSource(dataSource);

        factoryBean.setPlugins(mybatisPlusConfig.mybatisPlusInterceptor());
        
        return factoryBean.getObject();
    }

    @Bean("empSqlSessionTemplate")
    public SqlSessionTemplate empSqlSessionTemplate(
            @Qualifier("empSqlSessionFactory")
            SqlSessionFactory sqlSessionFactory) {

        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
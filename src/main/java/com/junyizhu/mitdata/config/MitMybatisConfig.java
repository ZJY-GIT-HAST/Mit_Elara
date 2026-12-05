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
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
@MapperScan(
        basePackages = "com.junyizhu.mitdata.mapper.mit",
        sqlSessionTemplateRef = "mitSqlSessionTemplate"
)
public class MitMybatisConfig {

    @Primary
    @ConfigurationProperties(prefix = "spring.datasource.mit")
    @Bean
    public DataSource mitDataSource() {
        return DataSourceBuilder.create().build();
    }

    @Primary
    @Bean("mitSqlSessionFactory")
    public SqlSessionFactory mitSqlSessionFactory(
            @Qualifier("mitDataSource") DataSource dataSource)
            throws Exception {

        MybatisSqlSessionFactoryBean factoryBean =
                new MybatisSqlSessionFactoryBean();

        factoryBean.setDataSource(dataSource);

        return factoryBean.getObject();
    }

    @Primary
    @Bean("mitSqlSessionTemplate")
    public SqlSessionTemplate mitSqlSessionTemplate(
            @Qualifier("mitSqlSessionFactory") SqlSessionFactory sqlSessionFactory) {

        return new SqlSessionTemplate(sqlSessionFactory);
    }


}

package com.insurance.util;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletContext;

import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.Template;
import org.apache.velocity.runtime.RuntimeServices;
import org.apache.velocity.runtime.RuntimeSingleton;
import org.apache.velocity.runtime.parser.ParseException;
import org.apache.velocity.runtime.parser.node.SimpleNode;

/**
 * Velocity工具类
 * 在老旧保险系统中，通常使用Velocity作为模板引擎来生成HTML页面
 */
public class VelocityUtil {
    // VelocityEngine实例
    private static VelocityEngine velocityEngine = null;
    
    // 模板基础路径
    private static final String TEMPLATE_PATH = "/WEB-INF/templates/";
    
    /**
     * 初始化VelocityEngine
     */
    static {
        try {
            velocityEngine = new VelocityEngine();
            
            // 配置VelocityEngine
            Properties props = new Properties();
            props.setProperty("resource.loader", "webapp");
            props.setProperty("webapp.resource.loader.class", 
                             "org.apache.velocity.tools.view.WebappResourceLoader");
            props.setProperty("webapp.resource.loader.path", TEMPLATE_PATH);
            props.setProperty("runtime.log.logsystem.class", 
                             "org.apache.velocity.runtime.log.SimpleLog4JLogSystem");
            props.setProperty("runtime.log.logsystem.log4j.category", "velocity");
            props.setProperty("input.encoding", "UTF-8");
            props.setProperty("output.encoding", "UTF-8");
            
            velocityEngine.init(props);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 渲染Velocity模板
     * @param request HttpServletRequest对象
     * @param response HttpServletResponse对象
     * @param templateName 模板名称
     * @throws IOException IO异常
     */
    public static void render(HttpServletRequest request, HttpServletResponse response, 
                             String templateName) throws IOException {
        try {
            // 创建Velocity上下文
            VelocityContext context = new VelocityContext();
            
            // 将request中的属性添加到上下文
            java.util.Enumeration<String> attrNames = request.getAttributeNames();
            while (attrNames.hasMoreElements()) {
                String attrName = attrNames.nextElement();
                Object attrValue = request.getAttribute(attrName);
                context.put(attrName, attrValue);
            }
            
            // 将session中的属性添加到上下文
            if (request.getSession(false) != null) {
                java.util.Enumeration<String> sessionAttrNames = request.getSession().getAttributeNames();
                while (sessionAttrNames.hasMoreElements()) {
                    String attrName = sessionAttrNames.nextElement();
                    Object attrValue = request.getSession().getAttribute(attrName);
                    context.put(attrName, attrValue);
                }
            }
            
            // 获取模板
            Template template = velocityEngine.getTemplate(templateName, "UTF-8");
            
            // 合并模板和数据
            StringWriter writer = new StringWriter();
            template.merge(context, writer);
            
            // 设置响应内容类型和编码
            response.setContentType("text/html;charset=UTF-8");
            
            // 输出结果
            response.getWriter().print(writer.toString());
            response.getWriter().flush();
            
        } catch (Exception e) {
            throw new IOException("渲染Velocity模板时发生错误: " + templateName, e);
        }
    }
    
    /**
     * 使用字符串模板渲染内容
     * @param templateContent 模板内容
     * @param context 数据上下文
     * @return 渲染后的内容
     * @throws ParseException 解析异常
     */
    public static String renderString(String templateContent, VelocityContext context) 
            throws ParseException {
        try {
            RuntimeServices runtimeServices = RuntimeSingleton.getRuntimeServices();
            SimpleNode node = runtimeServices.parse(templateContent, "StringTemplate");
            
            Template template = new Template();
            template.setRuntimeServices(runtimeServices);
            template.setData(node);
            template.initDocument();
            
            StringWriter writer = new StringWriter();
            template.merge(context, writer);
            
            return writer.toString();
        } catch (Exception e) {
            throw new ParseException("渲染字符串模板时发生错误", e);
        }
    }
}
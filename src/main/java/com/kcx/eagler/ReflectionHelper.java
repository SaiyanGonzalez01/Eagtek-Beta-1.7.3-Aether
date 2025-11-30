package com.kcx.eagler;

import java.util.Collection;
import java.util.HashSet;

import org.teavm.classlib.ReflectionContext;
import org.teavm.classlib.ReflectionSupplier;
import org.teavm.model.MethodDescriptor;

public class ReflectionHelper implements ReflectionSupplier
{
    @Override
    public Collection<String> getAccessibleFields(ReflectionContext context, String className) {
        var cls = context.getClassSource().get(className);
        var fields = new HashSet<String>();
        if (cls != null)
        {
	        for (var field : cls.getFields()) {
	            if (field.getAnnotations().get(Reflectable.class.getName()) != null) {
	                fields.add(field.getName());
	            }
	        }
        }
        return fields;
    }

	@Override
    public Collection<MethodDescriptor> getAccessibleMethods(ReflectionContext context, String className)
	{
        var cls = context.getClassSource().get(className);
        var methods = new HashSet<MethodDescriptor>();
        if (cls != null)
        {
	        for (var method : cls.getMethods())
	        {
	            if (method.getAnnotations().get(Reflectable.class.getName()) != null)
	            {
	            	System.out.println("reflectable init() : "+className);
	                methods.add(method.getDescriptor());
	            }
	        }
        }
        return methods;
    }
}

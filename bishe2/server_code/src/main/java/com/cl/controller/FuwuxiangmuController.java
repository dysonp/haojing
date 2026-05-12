package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.FuwuxiangmuEntity;
import com.cl.entity.view.FuwuxiangmuView;

import com.cl.service.FuwuxiangmuService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 服务项目
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-02 13:11:26
 */
@RestController
@RequestMapping("/fuwuxiangmu")
public class FuwuxiangmuController {
    @Autowired
    private FuwuxiangmuService fuwuxiangmuService;

    @Autowired
    private StoreupService storeupService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FuwuxiangmuEntity fuwuxiangmu,
                                                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                            if(tableName.equals("gongzuorenyuan")) {
                    fuwuxiangmu.setGonghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                        EntityWrapper<FuwuxiangmuEntity> ew = new EntityWrapper<FuwuxiangmuEntity>();
                                                                                                                                                                                                                                                                                            
        
        
        PageUtils page = fuwuxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fuwuxiangmu), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,FuwuxiangmuEntity fuwuxiangmu, 
		HttpServletRequest request){
        EntityWrapper<FuwuxiangmuEntity> ew = new EntityWrapper<FuwuxiangmuEntity>();

		PageUtils page = fuwuxiangmuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, fuwuxiangmu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FuwuxiangmuEntity fuwuxiangmu){
       	EntityWrapper<FuwuxiangmuEntity> ew = new EntityWrapper<FuwuxiangmuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( fuwuxiangmu, "fuwuxiangmu")); 
        return R.ok().put("data", fuwuxiangmuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FuwuxiangmuEntity fuwuxiangmu){
        EntityWrapper< FuwuxiangmuEntity> ew = new EntityWrapper< FuwuxiangmuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( fuwuxiangmu, "fuwuxiangmu")); 
		FuwuxiangmuView fuwuxiangmuView =  fuwuxiangmuService.selectView(ew);
		return R.ok("查询服务项目成功").put("data", fuwuxiangmuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FuwuxiangmuEntity fuwuxiangmu = fuwuxiangmuService.selectById(id);
		fuwuxiangmu = fuwuxiangmuService.selectView(new EntityWrapper<FuwuxiangmuEntity>().eq("id", id));
        return R.ok().put("data", fuwuxiangmu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FuwuxiangmuEntity fuwuxiangmu = fuwuxiangmuService.selectById(id);
		fuwuxiangmu = fuwuxiangmuService.selectView(new EntityWrapper<FuwuxiangmuEntity>().eq("id", id));
        return R.ok().put("data", fuwuxiangmu);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        FuwuxiangmuEntity fuwuxiangmu = fuwuxiangmuService.selectById(id);
        if(type.equals("1")) {
        	fuwuxiangmu.setThumbsupNumber(fuwuxiangmu.getThumbsupNumber()+1);
        } else {
        	fuwuxiangmu.setCrazilyNumber(fuwuxiangmu.getCrazilyNumber()+1);
        }
        fuwuxiangmuService.updateById(fuwuxiangmu);
        return R.ok("投票成功");
    }

    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增服务项目")
    public R save(@RequestBody FuwuxiangmuEntity fuwuxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fuwuxiangmu);
        fuwuxiangmuService.insert(fuwuxiangmu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增服务项目")
    @RequestMapping("/add")
    public R add(@RequestBody FuwuxiangmuEntity fuwuxiangmu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(fuwuxiangmu);
        fuwuxiangmuService.insert(fuwuxiangmu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改服务项目")
    public R update(@RequestBody FuwuxiangmuEntity fuwuxiangmu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(fuwuxiangmu);
        fuwuxiangmuService.updateById(fuwuxiangmu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除服务项目")
    public R delete(@RequestBody Long[] ids){
        fuwuxiangmuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}

package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysBanners;
import com.ruoyi.system.service.ISysBannersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 轮播图Controller
 *
 * @author sunzx
 * @date 2024-05-07
 */
@RestController
@RequestMapping("/system/banners")
public class SysBannersController extends BaseController {
    @Autowired
    private ISysBannersService sysBannersService;

    /**
     * 查询轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('system:banners:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysBanners sysBanners) {
        startPage();
        List<SysBanners> list = sysBannersService.selectSysBannersList(sysBanners);
        return getDataTable(list);
    }

    /**
     * 导出轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('system:banners:export')")
    @Log(title = "轮播图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysBanners sysBanners) {
        List<SysBanners> list = sysBannersService.selectSysBannersList(sysBanners);
        ExcelUtil<SysBanners> util = new ExcelUtil<SysBanners>(SysBanners.class);
        util.exportExcel(response, list, "轮播图数据");
    }

    /**
     * 获取轮播图详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:banners:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysBannersService.selectSysBannersById(id));
    }

    /**
     * 新增轮播图
     */
    @PreAuthorize("@ss.hasPermi('system:banners:add')")
    @Log(title = "轮播图", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysBanners sysBanners) {
        sysBanners.setCreateBy(getLoginUser().getUser().getNickName());
        sysBanners.setUpdateBy(getLoginUser().getUser().getNickName());
        return toAjax(sysBannersService.insertSysBanners(sysBanners));
    }

    /**
     * 修改轮播图
     */
    @PreAuthorize("@ss.hasPermi('system:banners:edit')")
    @Log(title = "轮播图", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysBanners sysBanners) {
        sysBanners.setUpdateBy(getLoginUser().getUser().getNickName());
        return toAjax(sysBannersService.updateSysBanners(sysBanners));
    }

    /**
     * 删除轮播图
     */
    @PreAuthorize("@ss.hasPermi('system:banners:remove')")
    @Log(title = "轮播图", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(sysBannersService.deleteSysBannersByIds(ids));
    }
}

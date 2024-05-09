package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SysErrorRecords;
import com.ruoyi.system.service.ISysErrorRecordsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 异常记录Controller
 * 
 * @author sunzx
 * @date 2024-05-07
 */
@RestController
@RequestMapping("/system/records")
public class SysErrorRecordsController extends BaseController
{
    @Autowired
    private ISysErrorRecordsService sysErrorRecordsService;

    /**
     * 查询异常记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:records:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysErrorRecords sysErrorRecords)
    {
        startPage();
        List<SysErrorRecords> list = sysErrorRecordsService.selectSysErrorRecordsList(sysErrorRecords);
        return getDataTable(list);
    }

    /**
     * 导出异常记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:records:export')")
    @Log(title = "异常记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysErrorRecords sysErrorRecords)
    {
        List<SysErrorRecords> list = sysErrorRecordsService.selectSysErrorRecordsList(sysErrorRecords);
        ExcelUtil<SysErrorRecords> util = new ExcelUtil<SysErrorRecords>(SysErrorRecords.class);
        util.exportExcel(response, list, "异常记录数据");
    }

    /**
     * 获取异常记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:records:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(sysErrorRecordsService.selectSysErrorRecordsById(id));
    }

    /**
     * 新增异常记录
     */
    @PreAuthorize("@ss.hasPermi('system:records:add')")
    @Log(title = "异常记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysErrorRecords sysErrorRecords)
    {
        return toAjax(sysErrorRecordsService.insertSysErrorRecords(sysErrorRecords));
    }

    /**
     * 修改异常记录
     */
    @PreAuthorize("@ss.hasPermi('system:records:edit')")
    @Log(title = "异常记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysErrorRecords sysErrorRecords)
    {
        return toAjax(sysErrorRecordsService.updateSysErrorRecords(sysErrorRecords));
    }

    /**
     * 删除异常记录
     */
    @PreAuthorize("@ss.hasPermi('system:records:remove')")
    @Log(title = "异常记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(sysErrorRecordsService.deleteSysErrorRecordsByIds(ids));
    }
}

package com.ruoyi.web.controller.api;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysArea;
import com.ruoyi.system.domain.SysBanners;
import com.ruoyi.system.domain.SysErrorRecords;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * app接口
 */
@RestController
@RequestMapping("/app/api")
public class ApiController extends BaseController {
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysRoleService roleService;
    @Autowired
    private ISysPostService postService;
    @Autowired
    private ISysBannersService sysBannersService;
    @Autowired
    private ISysNoticeService sysNoticeService;
    @Autowired
    private ISysAreaService sysAreaService;
    @Autowired
    private ISysErrorRecordsService sysErrorRecordsService;

    /**
     * 根据用户编号获取详细信息
     */
    @GetMapping("/getUserInfo/{userId}")
    public AjaxResult getUserInfo(@PathVariable(value = "userId") Long userId) {
        userService.checkUserDataScope(userId);
        AjaxResult ajax = AjaxResult.success();
        List<SysRole> roles = roleService.selectRoleAll();
        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        ajax.put("posts", postService.selectPostAll());
        if (StringUtils.isNotNull(userId)) {
            SysUser sysUser = userService.selectUserById(userId);
            ajax.put(AjaxResult.DATA_TAG, sysUser);
            ajax.put("postIds", postService.selectPostListByUserId(userId));
            ajax.put("roleIds", sysUser.getRoles().stream().map(SysRole::getRoleId).collect(Collectors.toList()));
        }
        return ajax;
    }

    /**
     * 查询轮播图列表
     */
    @GetMapping("/getBannerList")
    public AjaxResult getBannerList(SysBanners sysBanners) {
        List<SysBanners> list = sysBannersService.selectSysBannersList(sysBanners);
        return success(list);
    }

    /**
     * 查询公告列表
     *
     * @param notice
     * @return
     */
    @GetMapping("/getNoticeList")
    public TableDataInfo getNoticeList(SysNotice notice) {
        startPage();
        List<SysNotice> list = sysNoticeService.selectNoticeList(notice);
        return getDataTable(list);
    }

    /**
     * 查询公告详情
     *
     * @param id
     * @return
     */
    @GetMapping(value = "/getNoticeInfo/{id}")
    public AjaxResult getNoticeInfo(@PathVariable Long id) {
        return success(sysNoticeService.selectNoticeById(id));
    }

    /**
     * 查询区域列表
     */
    @GetMapping("/getAreaList")
    public AjaxResult getAreaList(SysArea sysArea) {
        List<SysArea> list = sysAreaService.selectSysAreaList(sysArea);
        return success(list);
    }

    /**
     * 新增异常记录
     */
    @PostMapping("/addErrorRecords")
    public AjaxResult addErrorRecords(@RequestBody SysErrorRecords sysErrorRecords) {
        // 发送消息
        SysArea area = sysAreaService.selectSysAreaById(sysErrorRecords.getAreaId());
        String message = "用户【" + getUsername() + "】在【" + area.getAddress() + sysErrorRecords.getLocation() + "】上报了异常【" +
                sysErrorRecords.getTitle() + "】";
        SysNotice sysNotice = new SysNotice();
        sysNotice.setNoticeType("1");
        sysNotice.setNoticeTitle(message);
        sysNotice.setNoticeContent(sysErrorRecords.getContent());
        sysNoticeService.insertNotice(sysNotice);
        sysErrorRecords.setUserId(getUserId());
        return toAjax(sysErrorRecordsService.insertSysErrorRecords(sysErrorRecords));
    }

    /**
     * 查询异常记录列表
     */
    @GetMapping("/getErrorRecordsList")
    public TableDataInfo getErrorRecordsList(SysErrorRecords sysErrorRecords)
    {
        startPage();
        List<SysErrorRecords> list = sysErrorRecordsService.selectSysErrorRecordsList(sysErrorRecords);
        list.forEach(item -> {
            SysArea area = sysAreaService.selectSysAreaById(item.getAreaId());
            item.setAreaName(area.getName());
            item.setAreaAddress(area.getAddress());
        });
        return getDataTable(list);
    }
}

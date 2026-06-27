package org.dromara.demo.service.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.idev.excel.write.metadata.WriteSheet;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.constant.SystemConstants;
import org.dromara.common.core.utils.StreamUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.excel.core.DropDownOptions;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.excel.utils.ExcelWriterWrapper;
import org.dromara.demo.domain.vo.ExportDemoVo;
import org.dromara.demo.service.IExportExcelService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 瀵煎嚭涓嬫媺妗咵xcel绀轰緥
 *
 * @author Emil.Zhang
 */
@Service
@RequiredArgsConstructor
public class ExportExcelServiceImpl implements IExportExcelService {

    @Override
    public void exportWithOptions(HttpServletResponse response) {
        // 鍒涘缓琛ㄦ牸鏁版嵁锛屼笟鍔′腑涓€鑸€氳繃鏁版嵁搴撴煡璇?
        List<ExportDemoVo> excelDataList = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            // 妯℃嫙鏁版嵁搴撲腑鐨勪竴鏉℃暟鎹?
            ExportDemoVo everyRowData = new ExportDemoVo();
            everyRowData.setNickName("鐢ㄦ埛-" + i);
            everyRowData.setUserStatus(SystemConstants.NORMAL);
            everyRowData.setGender("1");
            everyRowData.setPhoneNumber(String.format("175%08d", i));
            everyRowData.setEmail(String.format("175%08d", i) + "@163.com");
            everyRowData.setProvinceId(i);
            everyRowData.setCityId(i);
            everyRowData.setAreaId(i);
            excelDataList.add(everyRowData);
        }

        // 閫氳繃@ExcelIgnoreUnannotated閰嶅悎@ExcelProperty鍚堢悊鏄剧ず闇€瑕佺殑鍒?
        // 骞堕€氳繃@DropDown娉ㄨВ鎸囧畾涓嬫媺鍊硷紝鎴栬€呴€氳繃鍒涘缓ExcelOptions鏉ユ寚瀹氫笅鎷夋
        // 浣跨敤ExcelOptions鏃跺缓璁寚瀹氬垪index锛岄槻姝㈠嚭鐜颁笅鎷夊垪瑙ｆ瀽涓嶅榻?

        // 棣栧厛浠庢暟鎹簱涓煡璇笅鎷夋鍐呯殑鍙€夐」
        // 杩欓噷妯℃嫙鏌ヨ缁撴灉
        List<DemoCityData> provinceList = getProvinceList(),
            cityList = getCityList(provinceList),
            areaList = getAreaList(cityList);
        int provinceIndex = 5, cityIndex = 6, areaIndex = 7;

        DropDownOptions provinceToCity = DropDownOptions.buildLinkedOptions(
            provinceList,
            provinceIndex,
            cityList,
            cityIndex,
            DemoCityData::getId,
            DemoCityData::getPid,
            everyOptions -> DropDownOptions.createOptionValue(
                everyOptions.getName(),
                everyOptions.getId()
            )
        );

        DropDownOptions cityToArea = DropDownOptions.buildLinkedOptions(
            cityList,
            cityIndex,
            areaList,
            areaIndex,
            DemoCityData::getId,
            DemoCityData::getPid,
            everyOptions -> DropDownOptions.createOptionValue(
                everyOptions.getName(),
                everyOptions.getId()
            )
        );

        // 鎶婃墍鏈夌殑涓嬫媺妗嗗瓨鍌?
        List<DropDownOptions> options = new ArrayList<>();
        options.add(provinceToCity);
        options.add(cityToArea);

        // 鍒版涓烘鎵€鏈夌殑涓嬫媺妗嗗彲閫夐」宸插叏閮ㄩ厤缃畬姣?

        // 鎺ヤ笅鏉ラ渶瑕佸皢Excel涓殑灞曠ず鏁版嵁杞崲涓哄搴旂殑涓嬫媺閫?
        List<ExportDemoVo> outList = StreamUtils.toList(excelDataList, everyRowData -> {
            // 鍙渶瑕佸鐞嗘病鏈変娇鐢ˊExcelDictFormat娉ㄨВ鐨勪笅鎷夋
            // 涓€鑸潵璇达紝鍙互鐩存帴鍦ㄦ暟鎹簱鏌ヨ鍗虫煡璇㈠嚭鐪佸競鍘夸俊鎭紝杩欓噷閫氳繃妯℃嫙鎿嶄綔璧嬪€?
            everyRowData.setProvince(buildOptions(provinceList, everyRowData.getProvinceId()));
            everyRowData.setCity(buildOptions(cityList, everyRowData.getCityId()));
            everyRowData.setArea(buildOptions(areaList, everyRowData.getAreaId()));
            return everyRowData;
        });

        ExcelUtil.exportExcel(outList, "导出数据", ExportDemoVo.class, response, options);
    }

    private String buildOptions(List<DemoCityData> cityDataList, Integer id) {
        Map<Integer, List<DemoCityData>> groupByIdMap =
            cityDataList.stream().collect(Collectors.groupingBy(DemoCityData::getId));
        if (groupByIdMap.containsKey(id)) {
            DemoCityData demoCityData = groupByIdMap.get(id).get(0);
            return DropDownOptions.createOptionValue(demoCityData.getName(), demoCityData.getId());
        } else {
            return StrUtil.EMPTY;
        }
    }

    /**
     * 妯℃嫙鏌ヨ鏁版嵁搴撴搷浣?
     *
     * @return /
     */
    private List<DemoCityData> getProvinceList() {
        List<DemoCityData> provinceList = new ArrayList<>();

        // 瀹為檯涓氬姟涓竴鑸噰鐢ㄦ暟鎹簱璇诲彇鐨勫舰寮忥紝杩欓噷鐩存帴鎷兼帴鍒涘缓
        provinceList.add(new DemoCityData(0, null, "P100000"));
        provinceList.add(new DemoCityData(1, null, "P200000"));
        provinceList.add(new DemoCityData(2, null, "P300000"));

        return provinceList;
    }

    /**
     * 妯℃嫙鏌ユ壘鏁版嵁搴撴搷浣滐紝闇€瑕佽繛甯︽煡璇㈠嚭鐪佺殑鏁版嵁
     *
     * @param provinceList 妯℃嫙鐨勭埗鐪佹暟鎹?
     * @return /
     */
    private List<DemoCityData> getCityList(List<DemoCityData> provinceList) {
        List<DemoCityData> cityList = new ArrayList<>();

        // 瀹為檯涓氬姟涓竴鑸噰鐢ㄦ暟鎹簱璇诲彇鐨勫舰寮忥紝杩欓噷鐩存帴鎷兼帴鍒涘缓
        cityList.add(new DemoCityData(0, 0, "C110000"));
        cityList.add(new DemoCityData(1, 0, "C120000"));
        cityList.add(new DemoCityData(2, 1, "C210000"));
        cityList.add(new DemoCityData(3, 1, "C220000"));
        cityList.add(new DemoCityData(4, 1, "C230000"));

        selectParentData(provinceList, cityList);

        return cityList;
    }

    /**
     * 妯℃嫙鏌ユ壘鏁版嵁搴撴搷浣滐紝闇€瑕佽繛甯︽煡璇㈠嚭甯傜殑鏁版嵁
     *
     * @param cityList 妯℃嫙鐨勭埗甯傛暟鎹?
     * @return /
     */
    private List<DemoCityData> getAreaList(List<DemoCityData> cityList) {
        List<DemoCityData> areaList = new ArrayList<>();

        int minCount = 500;
        int maxCount = 10000;

        // 瀹為檯涓氬姟涓竴鑸噰鐢ㄦ暟鎹簱璇诲彇鐨勫舰寮忥紝杩欓噷鐩存帴鎷兼帴鍒涘缓
        for (int i = 0; i < RandomUtil.randomInt(minCount, maxCount); i++) {
            areaList.add(new DemoCityData(areaList.size(), 0, String.format("A11%04d", i)));
        }

        for (int i = 0; i < RandomUtil.randomInt(minCount, maxCount); i++) {
            areaList.add(new DemoCityData(areaList.size(), 1, String.format("A12%04d", i)));
        }

        for (int i = 0; i < RandomUtil.randomInt(minCount, maxCount); i++) {
            areaList.add(new DemoCityData(areaList.size(), 2, String.format("A21%04d", i)));
        }

        for (int i = 0; i < RandomUtil.randomInt(minCount, maxCount); i++) {
            areaList.add(new DemoCityData(areaList.size(), 3, String.format("A22%04d", i)));
        }

        for (int i = 0; i < RandomUtil.randomInt(minCount, maxCount); i++) {
            areaList.add(new DemoCityData(areaList.size(), 4, String.format("A23%04d", i)));
        }

        selectParentData(cityList, areaList);

        return areaList;
    }

    /**
     * 妯℃嫙鏁版嵁搴撶殑鏌ヨ鐖舵暟鎹搷浣?
     *
     * @param parentList /
     * @param sonList    /
     */
    private void selectParentData(List<DemoCityData> parentList, List<DemoCityData> sonList) {
        Map<Integer, List<DemoCityData>> parentGroupByIdMap =
            parentList.stream().collect(Collectors.groupingBy(DemoCityData::getId));

        sonList.forEach(everySon -> {
            if (parentGroupByIdMap.containsKey(everySon.getPid())) {
                everySon.setPData(parentGroupByIdMap.get(everySon.getPid()).get(0));
            }
        });
    }

    /**
     * 妯℃嫙鐨勬暟鎹簱鐪佸競鍘?
     */
    @Data
    private static class DemoCityData {
        /**
         * 鏁版嵁搴搃d瀛楁
         */
        private Integer id;
        /**
         * 鏁版嵁搴損id瀛楁
         */
        private Integer pid;
        /**
         * 鏁版嵁搴搉ame瀛楁
         */
        private String name;
        /**
         * MyBatisPlus杩炲甫鏌ヨ鐖舵暟鎹?
         */
        private DemoCityData pData;

        public DemoCityData(Integer id, Integer pid, String name) {
            this.id = id;
            this.pid = pid;
            this.name = name;
        }
    }


    @Override
    public void customExport(HttpServletResponse response) throws IOException {
        String filename = ExcelUtil.encodingFilename("导出数据");
        FileUtils.setAttachmentResponseHeader(response, filename);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8");

        ExcelUtil.exportExcel(ExportDemoVo.class, response.getOutputStream(), wrapper -> {
            // 鍒涘缓琛ㄦ牸鏁版嵁锛屼笟鍔′腑涓€鑸€氳繃鏁版嵁搴撴煡璇?
            List<ExportDemoVo> excelDataList = new ArrayList<>();
            for (int i = 0; i < 30; i++) {
                // 妯℃嫙鏁版嵁搴撲腑鐨勪竴鏉℃暟鎹?
                ExportDemoVo everyRowData = new ExportDemoVo();
                everyRowData.setNickName("鐢ㄦ埛-" + i);
                everyRowData.setUserStatus(SystemConstants.NORMAL);
                everyRowData.setGender("1");
                everyRowData.setPhoneNumber(String.format("175%08d", i));
                everyRowData.setEmail(String.format("175%08d", i) + "@163.com");
                everyRowData.setProvinceId(i);
                everyRowData.setCityId(i);
                everyRowData.setAreaId(i);
                excelDataList.add(everyRowData);
            }

            // 鍒涘缓琛ㄦ牸
            WriteSheet sheet = ExcelWriterWrapper.sheetBuilder("鑷畾涔夊鍑篸emo")
                // 鍚堝苟鍗曞厓鏍?
                // .registerWriteHandler(new CellMergeStrategy(excelDataList, true))
                .build();


            wrapper.write(excelDataList, sheet);

            List<ExportDemoVo> excelDataList2 = new ArrayList<>();
            for (int i = 0; i < 20; i++) {
                int index = 1000 + i;
                // 妯℃嫙鏁版嵁搴撲腑鐨勪竴鏉℃暟鎹?
                ExportDemoVo everyRowData = new ExportDemoVo();
                everyRowData.setNickName("鐢ㄦ埛-" + index);
                everyRowData.setUserStatus(SystemConstants.NORMAL);
                everyRowData.setGender("1");
                everyRowData.setPhoneNumber(String.format("175%08d", index));
                everyRowData.setEmail(String.format("175%08d", index) + "@163.com");
                everyRowData.setProvinceId(index);
                everyRowData.setCityId(index);
                everyRowData.setAreaId(index);
                excelDataList2.add(everyRowData);
            }

            wrapper.write(excelDataList2, sheet);

            // 鎴栬€呭湪鍚屼竴涓猠xcel涓垱寤哄涓〃鏍?
            // WriteSheet sheet2 = ExcelWriterWrapper.sheetBuilder("鑷畾涔夊鍑篸emo2").build();
            // wrapper.write(excelDataList2, sheet2);
        });
    }
}

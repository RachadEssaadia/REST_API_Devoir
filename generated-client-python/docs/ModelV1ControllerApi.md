# swagger_client.ModelV1ControllerApi

All URIs are relative to *http://localhost:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_all_models1**](ModelV1ControllerApi.md#get_all_models1) | **GET** /api/v1/models | 
[**search_models**](ModelV1ControllerApi.md#search_models) | **GET** /api/v1/models/search | 

# **get_all_models1**
> ListResponseModelPreviewDto get_all_models1(page=page, limit=limit)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelV1ControllerApi()
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)

try:
    api_response = api_instance.get_all_models1(page=page, limit=limit)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelV1ControllerApi->get_all_models1: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]

### Return type

[**ListResponseModelPreviewDto**](ListResponseModelPreviewDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **search_models**
> ListResponseModelPreviewDto search_models(page=page, limit=limit, sort_by=sort_by, direction=direction, framework=framework, search=search)



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.ModelV1ControllerApi()
page = 0 # object |  (optional) (default to 0)
limit = 10 # object |  (optional) (default to 10)
sort_by = publishDate # object |  (optional) (default to publishDate)
direction = DESC # object |  (optional) (default to DESC)
framework = NULL # object |  (optional)
search = NULL # object |  (optional)

try:
    api_response = api_instance.search_models(page=page, limit=limit, sort_by=sort_by, direction=direction, framework=framework, search=search)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling ModelV1ControllerApi->search_models: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **page** | [**object**](.md)|  | [optional] [default to 0]
 **limit** | [**object**](.md)|  | [optional] [default to 10]
 **sort_by** | [**object**](.md)|  | [optional] [default to publishDate]
 **direction** | [**object**](.md)|  | [optional] [default to DESC]
 **framework** | [**object**](.md)|  | [optional] 
 **search** | [**object**](.md)|  | [optional] 

### Return type

[**ListResponseModelPreviewDto**](ListResponseModelPreviewDto.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)


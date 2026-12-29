# swagger_client.TagControllerApi

All URIs are relative to *http://localhost:8081*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_all_tags**](TagControllerApi.md#get_all_tags) | **GET** /api/tags | 

# **get_all_tags**
> object get_all_tags()



### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.TagControllerApi()

try:
    api_response = api_instance.get_all_tags()
    pprint(api_response)
except ApiException as e:
    print("Exception when calling TagControllerApi->get_all_tags: %s\n" % e)
```

### Parameters
This endpoint does not need any parameter.

### Return type

**object**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: */*

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)


package com.jibbs.test.rest.api.v1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/v1/")
public class BackendTestController
{
	@GetMapping(value = "multiply", params= {"value1", "value2"})
	@ResponseBody
	public Long multiplyValues(@RequestParam("value1")Long value1, @RequestParam("value2")Long value2)
	{
		Long value = value1 * value2;
		return value;
	}
	
	@GetMapping(value = "add", params= {"value1", "value2"})
	@ResponseBody
	public Long addValues(@RequestParam("value1")Long value1, @RequestParam("value2")Long value2)
	{
		Long value = value1 + value2;
		return value;
	}
}

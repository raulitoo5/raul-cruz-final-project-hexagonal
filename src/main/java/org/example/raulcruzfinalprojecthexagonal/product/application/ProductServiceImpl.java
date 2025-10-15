package org.example.raulcruzfinalprojecthexagonal.product.application;

import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.EntityNotFound;
import org.example.raulcruzfinalprojecthexagonal.product.domain.Product;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.CreateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.UpdateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.FullProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.SimpleProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.repository.ProductRepositoryJpa;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;
import org.example.raulcruzfinalprojecthexagonal.utils.mapper.GlobalMapper;
import org.example.raulcruzfinalprojecthexagonal.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private GlobalMapper globalMapper;
    @Autowired
    private ProductRepositoryJpa productRepository;

    @Override
    @Transactional
    public CreateProductDto save(CreateProductDto createProductDto) {
        productRepository.save(globalMapper.createProductDtoToProduct(createProductDto));
        return createProductDto;
    }

    @Override
    @Transactional(readOnly = true)
    public FullProductOutputDto findById(Long id) throws IllegalArgumentException {
        Validator.validateInt(id, Messages.INVALID_ID);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.PRODUCT_NOT_FOUND));

        return globalMapper.productToFullProductOutputDto(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SimpleProductOutputDto> findAll() {
        List<Product> products = productRepository.findAll();

        return products.stream().map(product -> globalMapper.productToSimpleProductOutputDto(product)).toList();
    }

    @Override
    @Transactional
    public SimpleProductOutputDto updateProduct(UpdateProductDto updateProductDto, Long id) throws IllegalArgumentException, EntityNotFound {
        Validator.validateInt(id, Messages.INVALID_ID);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.PRODUCT_NOT_FOUND));

        globalMapper.updateProduct(updateProductDto, product);

        return globalMapper.productToSimpleProductOutputDto(product);
    }

    @Override
    public boolean deleteById(Long id) throws IllegalArgumentException, EntityNotFound {
        Validator.validateInt(id, Messages.INVALID_ID);

        if(productRepository.existsById(id)){
            throw new EntityNotFound(Messages.PRODUCT_NOT_FOUND);
        }

        productRepository.deleteById(id);
        return true;
    }
}

